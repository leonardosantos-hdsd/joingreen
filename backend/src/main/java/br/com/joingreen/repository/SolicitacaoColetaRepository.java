package br.com.joingreen.repository;

import br.com.joingreen.entity.SolicitacaoColeta;
import br.com.joingreen.entity.StatusSolicitacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SolicitacaoColetaRepository extends JpaRepository<SolicitacaoColeta, Long> {

    // Solicitações de um usuário residencial
    List<SolicitacaoColeta> findByUsuarioResidencial_Id(Long usuarioId);

    // Coletas de um coletor específico
    List<SolicitacaoColeta> findByColetor_Id(Long coletorId);

    // Por status (AGUARDANDO, COLETADO, FINALIZADO, CANCELADO)
    List<SolicitacaoColeta> findByStatus(StatusSolicitacao status);

    // Disponíveis para coleta: status = AGUARDANDO e coletor ainda não definido
    List<SolicitacaoColeta> findByStatusAndColetorIsNull(StatusSolicitacao status);

    // Opcional: filtrar por data agendada (por ex., dia específico)
    List<SolicitacaoColeta> findByColetor_IdAndDataAgendada(Long coletorId, LocalDate dataAgendada);

    List<SolicitacaoColeta> findByUsuarioResidencial_IdAndDataAgendada(Long usuarioId, LocalDate dataAgendada);
}
