package br.com.joingreen.service;

import br.com.joingreen.dto.*;
import br.com.joingreen.entity.*;
import br.com.joingreen.repository.SolicitacaoColetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import br.com.joingreen.exception.BusinessException;
import br.com.joingreen.exception.NotFoundException;

@Service
public class SolicitacaoService {

    private final SolicitacaoColetaRepository solicitacaoColetaRepository;

    @Autowired
    public SolicitacaoService(SolicitacaoColetaRepository solicitacaoColetaRepository) {
        this.solicitacaoColetaRepository = solicitacaoColetaRepository;
    }

    // -------------------------
    // Fluxo RESIDENCIAL
    // -------------------------

    @Transactional
    public SolicitacaoResumoDTO criarSolicitacao(Usuario usuarioLogado, SolicitacaoCreateDTO dto) {
        SolicitacaoColeta solicitacao = new SolicitacaoColeta();
        solicitacao.setUsuarioResidencial(usuarioLogado);
        solicitacao.setStatus(StatusSolicitacao.AGUARDANDO);
        solicitacao.setDataSolicitacao(LocalDateTime.now());
        solicitacao.setDataAgendada(dto.getDataAgendada());
        solicitacao.setObservacao(dto.getObservacao());

        if (dto.getMateriais() != null) {
            dto.getMateriais().forEach(itemDTO -> {
                ItemColeta item = new ItemColeta();
                item.setTipo(itemDTO.getTipo());
                item.setQuantidadeEstimadaKg(itemDTO.getQuantidade());
                item.setEstado(itemDTO.getEstado());
                // quantidadeValidadaKg permanece null até validação
                solicitacao.adicionarItem(item);
            });
        }

        SolicitacaoColeta salva = solicitacaoColetaRepository.save(solicitacao);
        return mapToResumoDTO(salva);
    }

    @Transactional(readOnly = true)
    public List<SolicitacaoResumoDTO> listarMinhasSolicitacoes(Usuario usuarioLogado) {
        return solicitacaoColetaRepository.findByUsuarioResidencial_Id(usuarioLogado.getId())
                .stream()
                .map(this::mapToResumoDTO)
                .toList();
    }

    @Transactional
    public SolicitacaoResumoDTO atualizarSolicitacao(Usuario usuarioLogado, SolicitacaoUpdateDTO dto) {
        SolicitacaoColeta solicitacao = buscarSolcitacaoOuErro(dto.getId());

        validarDonoResidencial(usuarioLogado, solicitacao);

        if (solicitacao.getStatus() != StatusSolicitacao.AGUARDANDO) {
            // throw new RuntimeException("Só é possível atualizar solicitações com status AGUARDANDO.");
            throw new BusinessException("Só é possível atualizar solicitações com status AGUARDANDO.");
        }

        solicitacao.setDataAgendada(dto.getDataAgendada());
        solicitacao.setObservacao(dto.getObservacao());

        // limpar itens antigos e recriar
        solicitacao.getItens().clear();

        if (dto.getMateriais() != null) {
            dto.getMateriais().forEach(itemDTO -> {
                ItemColeta item = new ItemColeta();
                item.setTipo(itemDTO.getTipo());
                item.setQuantidadeEstimadaKg(itemDTO.getQuantidade());
                item.setEstado(itemDTO.getEstado());
                solicitacao.adicionarItem(item);
            });
        }

        SolicitacaoColeta salva = solicitacaoColetaRepository.save(solicitacao);
        return mapToResumoDTO(salva);
    }

    @Transactional
    public SolicitacaoResumoDTO cancelarSolicitacao(Usuario usuarioLogado, Long idSolicitacao) {
        SolicitacaoColeta solicitacao = buscarSolcitacaoOuErro(idSolicitacao);

        validarDonoResidencial(usuarioLogado, solicitacao);

        if (solicitacao.getStatus() != StatusSolicitacao.AGUARDANDO) {
            // throw new RuntimeException("Só é possível cancelar solicitações com status AGUARDANDO.");
            throw new BusinessException("Só é possível cancelar solicitações com status AGUARDANDO.");
        }

        solicitacao.setStatus(StatusSolicitacao.CANCELADO);
        SolicitacaoColeta salva = solicitacaoColetaRepository.save(solicitacao);

        return mapToResumoDTO(salva);
    }

    // -------------------------
    // Fluxo COLETOR
    // -------------------------

    @Transactional(readOnly = true)
    public List<SolicitacaoResumoDTO> listarDisponiveis(FiltroSolicitacoesDTO filtro) {
        List<SolicitacaoColeta> base =
                solicitacaoColetaRepository.findByStatusAndColetorIsNull(StatusSolicitacao.AGUARDANDO);

        return base.stream()
                .filter(s -> filtro.getData() == null || filtro.getData().equals(s.getDataAgendada()))
                .filter(s -> filtro.getStatus() == null || filtro.getStatus().equals(s.getStatus()))
                .map(this::mapToResumoDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SolicitacaoResumoDTO> listarMinhasColetas(Usuario usuarioColetor, FiltroSolicitacoesDTO filtro) {
        List<SolicitacaoColeta> base =
                solicitacaoColetaRepository.findByColetor_Id(usuarioColetor.getId());

        return base.stream()
                .filter(s -> filtro.getData() == null || filtro.getData().equals(s.getDataAgendada()))
                .filter(s -> filtro.getStatus() == null || filtro.getStatus().equals(s.getStatus()))
                .map(this::mapToResumoDTO)
                .toList();
    }

    @Transactional
    public SolicitacaoResumoDTO aceitarColeta(Usuario usuarioColetor, Long idSolicitacao) {
        SolicitacaoColeta solicitacao = buscarSolcitacaoOuErro(idSolicitacao);

        if (solicitacao.getStatus() != StatusSolicitacao.AGUARDANDO) {
            // throw new RuntimeException("Só é possível aceitar solicitações com status AGUARDANDO.");
            throw new BusinessException("Só é possível aceitar solicitações com status AGUARDANDO.");
        }

        solicitacao.setColetor(usuarioColetor);
        solicitacao.setStatus(StatusSolicitacao.COLETADO);

        SolicitacaoColeta salva = solicitacaoColetaRepository.save(solicitacao);
        return mapToResumoDTO(salva);
    }

    @Transactional
    public SolicitacaoResumoDTO finalizarColeta(Usuario usuarioColetor,
                                                Long idSolicitacao,
                                                FinalizarColetaRequestDTO request) {

        SolicitacaoColeta solicitacao = buscarSolcitacaoOuErro(idSolicitacao);
        validarColetorResponsavel(usuarioColetor, solicitacao);

        if (solicitacao.getStatus() != StatusSolicitacao.COLETADO) {
            // throw new RuntimeException("Só é possível finalizar coletas com status COLETADO.");
            throw new BusinessException("Só é possível finalizar coletas com status COLETADO.");
        }

        if (request != null &&
                request.getItensValidados() != null &&
                !request.getItensValidados().isEmpty()) {

            Map<TipoMaterial, ItemValidadoDTO> mapaValidados =
                    request.getItensValidados().stream()
                            .filter(iv -> iv.getTipo() != null)
                            .collect(Collectors.toMap(
                                    ItemValidadoDTO::getTipo,
                                    Function.identity(),
                                    (a, b) -> b
                            ));

            for (ItemColeta item : solicitacao.getItens()) {
                ItemValidadoDTO iv = mapaValidados.get(item.getTipo());
                if (iv != null) {
                    if (iv.getQuantidadeValidadaKg() != null) {
                        item.setQuantidadeValidadaKg(iv.getQuantidadeValidadaKg());
                    } else {
                        item.setQuantidadeValidadaKg(item.getQuantidadeEstimadaKg());
                    }
                    if (iv.getEstado() != null) {
                        item.setEstado(iv.getEstado());
                    }
                } else {
                    item.setQuantidadeValidadaKg(item.getQuantidadeEstimadaKg());
                }
            }
        } else {
            // se não vierem dados, copia estimada -> validada
            solicitacao.getItens()
                    .forEach(item -> item.setQuantidadeValidadaKg(item.getQuantidadeEstimadaKg()));
        }

        if (request != null && request.getFeedback() != null && !request.getFeedback().isBlank()) {
            solicitacao.setFeedback(request.getFeedback());
        }

        solicitacao.setStatus(StatusSolicitacao.FINALIZADO);
        SolicitacaoColeta salva = solicitacaoColetaRepository.save(solicitacao);

        return mapToResumoDTO(salva);
    }

    @Transactional
    public SolicitacaoResumoDTO adicionarFeedback(Usuario usuarioColetor,
                                                  Long idSolicitacao,
                                                  FeedbackDTO feedbackDTO) {

        SolicitacaoColeta solicitacao = buscarSolcitacaoOuErro(idSolicitacao);
        validarColetorResponsavel(usuarioColetor, solicitacao);

        solicitacao.setFeedback(feedbackDTO.getFeedback());
        SolicitacaoColeta salva = solicitacaoColetaRepository.save(solicitacao);

        return mapToResumoDTO(salva);
    }

    // -------------------------
    // Helpers internos
    // -------------------------

    // private SolicitacaoColeta buscarSolcitacaoOuErro(Long id) {
    //     return solicitacaoColetaRepository.findById(id)
    //             .orElseThrow(() -> new RuntimeException("Solicitação não encontrada. ID=" + id));
    // }
    private SolicitacaoColeta buscarSolcitacaoOuErro(Long id) {
        return solicitacaoColetaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Solicitação não encontrada. ID=" + id));
    }

    private void validarDonoResidencial(Usuario usuarioLogado, SolicitacaoColeta solicitacao) {
        if (!solicitacao.getUsuarioResidencial().getId().equals(usuarioLogado.getId())) {
            // throw new RuntimeException("Solicitação não pertence ao usuário logado.");
            throw new BusinessException("Solicitação não pertence ao usuário logado.");
        }
    }

    private void validarColetorResponsavel(Usuario coletor, SolicitacaoColeta solicitacao) {
        if (solicitacao.getColetor() == null ||
                !solicitacao.getColetor().getId().equals(coletor.getId())) {
            // throw new RuntimeException("Coleta não atribuída ao coletor logado.");
            throw new BusinessException("Coleta não atribuída ao coletor logado.");
        }
    }

    private SolicitacaoResumoDTO mapToResumoDTO(SolicitacaoColeta solicitacao) {
        SolicitacaoResumoDTO dto = new SolicitacaoResumoDTO();
        dto.setId(solicitacao.getId());
        dto.setStatus(solicitacao.getStatus());
        dto.setDataSolicitacao(solicitacao.getDataSolicitacao());
        dto.setDataAgendada(solicitacao.getDataAgendada());
        dto.setObservacao(solicitacao.getObservacao());
        dto.setFeedback(solicitacao.getFeedback());

        // materiais
        List<ItemMaterialResumoDTO> materiais = solicitacao.getItens().stream()
                .map(item -> {
                    ItemMaterialResumoDTO im = new ItemMaterialResumoDTO();
                    im.setTipo(item.getTipo());
                    im.setQuantidade(item.getQuantidadeEstimadaKg());
                    im.setQuantidadeValidadaKg(item.getQuantidadeValidadaKg());
                    im.setEstado(item.getEstado());
                    return im;
                })
                .toList();
        dto.setMateriais(materiais);

        // usuário residencial
        if (solicitacao.getUsuarioResidencial() != null) {
            dto.setUsuarioId(solicitacao.getUsuarioResidencial().getId());
            dto.setUsuarioNomeDeUsuario(solicitacao.getUsuarioResidencial().getNomeDeUsuario());
        }

        // coletor
        if (solicitacao.getColetor() != null) {
            dto.setColetorId(solicitacao.getColetor().getId());
            dto.setColetorNomeDeUsuario(solicitacao.getColetor().getNomeDeUsuario());
        }

        return dto;
    }
}
