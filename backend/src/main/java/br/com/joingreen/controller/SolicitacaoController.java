package br.com.joingreen.controller;

import br.com.joingreen.dto.*;
import br.com.joingreen.entity.Usuario;
import br.com.joingreen.service.SolicitacaoService;
import br.com.joingreen.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coletas")
public class SolicitacaoController {

    private final SolicitacaoService solicitacaoService;
    private final UsuarioService usuarioService;

    public SolicitacaoController(SolicitacaoService solicitacaoService, UsuarioService usuarioService) {
        this.solicitacaoService = solicitacaoService;
        this.usuarioService = usuarioService;
    }

    // -------------------------
    // Fluxo RESIDENCIAL
    // -------------------------

    @PreAuthorize("hasRole('RESIDENCIAL')")
    @PostMapping
    public ResponseEntity<SolicitacaoResumoDTO> criarSolicitacao(
            @Valid @RequestBody SolicitacaoCreateDTO dto) {

        Usuario usuarioLogado = usuarioService.getUsuarioLogado();
        SolicitacaoResumoDTO response = solicitacaoService.criarSolicitacao(usuarioLogado, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasRole('RESIDENCIAL')")
    @GetMapping("/minhas")
    public ResponseEntity<List<SolicitacaoResumoDTO>> listarMinhasSolicitacoes() {
        Usuario usuarioLogado = usuarioService.getUsuarioLogado();
        List<SolicitacaoResumoDTO> lista = solicitacaoService.listarMinhasSolicitacoes(usuarioLogado);
        return ResponseEntity.ok(lista);
    }

    @PreAuthorize("hasRole('RESIDENCIAL')")
    @PutMapping("/minhas")
    public ResponseEntity<SolicitacaoResumoDTO> atualizarSolicitacao(
            @Valid @RequestBody SolicitacaoUpdateDTO dto) {

        Usuario usuarioLogado = usuarioService.getUsuarioLogado();
        SolicitacaoResumoDTO response = solicitacaoService.atualizarSolicitacao(usuarioLogado, dto);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole('RESIDENCIAL')")
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<SolicitacaoResumoDTO> cancelarSolicitacao(@PathVariable Long id) {
        Usuario usuarioLogado = usuarioService.getUsuarioLogado();
        SolicitacaoResumoDTO response = solicitacaoService.cancelarSolicitacao(usuarioLogado, id);
        return ResponseEntity.ok(response);
    }

    // -------------------------
    // Fluxo COLETOR
    // -------------------------

    @PreAuthorize("hasRole('COLETOR')")
    @GetMapping("/disponiveis")
    public ResponseEntity<List<SolicitacaoResumoDTO>> listarDisponiveis(
            FiltroSolicitacoesDTO filtro) {

        List<SolicitacaoResumoDTO> lista = solicitacaoService.listarDisponiveis(filtro);
        return ResponseEntity.ok(lista);
    }

    @PreAuthorize("hasRole('COLETOR')")
    @GetMapping("/minhas-coletas")
    public ResponseEntity<List<SolicitacaoResumoDTO>> listarMinhasColetas(
            FiltroSolicitacoesDTO filtro) {

        Usuario usuarioColetor = usuarioService.getUsuarioLogado();
        List<SolicitacaoResumoDTO> lista =
                solicitacaoService.listarMinhasColetas(usuarioColetor, filtro);
        return ResponseEntity.ok(lista);
    }

    @PreAuthorize("hasRole('COLETOR')")
    @PatchMapping("/{id}/aceitar")
    public ResponseEntity<SolicitacaoResumoDTO> aceitarColeta(@PathVariable Long id) {
        Usuario usuarioColetor = usuarioService.getUsuarioLogado();
        SolicitacaoResumoDTO response = solicitacaoService.aceitarColeta(usuarioColetor, id);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole('COLETOR')")
    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<SolicitacaoResumoDTO> finalizarColeta(
            @PathVariable Long id,
            @RequestBody(required = false) FinalizarColetaRequestDTO request) {

        Usuario usuarioColetor = usuarioService.getUsuarioLogado();
        SolicitacaoResumoDTO response =
                solicitacaoService.finalizarColeta(usuarioColetor, id, request);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole('COLETOR')")
    @PatchMapping("/{id}/feedback")
    public ResponseEntity<SolicitacaoResumoDTO> adicionarFeedback(
            @PathVariable Long id,
            @Valid @RequestBody FeedbackDTO feedbackDTO) {

        Usuario usuarioColetor = usuarioService.getUsuarioLogado();
        SolicitacaoResumoDTO response =
                solicitacaoService.adicionarFeedback(usuarioColetor, id, feedbackDTO);
        return ResponseEntity.ok(response);
    }
}
