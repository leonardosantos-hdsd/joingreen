package br.com.joingreen.dto;

import br.com.joingreen.entity.StatusSolicitacao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class SolicitacaoResumoDTO {

    private Long id;
    private StatusSolicitacao status;
    private LocalDateTime dataSolicitacao;
    private LocalDate dataAgendada;
    private String observacao;
    private String feedback;

    private List<ItemMaterialResumoDTO> materiais;

    // usuário residencial (aparece pelo menos id e nomeDeUsuario)
    private Long usuarioId;
    private String usuarioNomeDeUsuario;

    // coletor (quando houver)
    private Long coletorId;
    private String coletorNomeDeUsuario;

    public SolicitacaoResumoDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }

    public void setStatus(StatusSolicitacao status) {
        this.status = status;
    }

    public LocalDateTime getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDateTime dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public LocalDate getDataAgendada() {
        return dataAgendada;
    }

    public void setDataAgendada(LocalDate dataAgendada) {
        this.dataAgendada = dataAgendada;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public List<ItemMaterialResumoDTO> getMateriais() {
        return materiais;
    }

    public void setMateriais(List<ItemMaterialResumoDTO> materiais) {
        this.materiais = materiais;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getUsuarioNomeDeUsuario() {
        return usuarioNomeDeUsuario;
    }

    public void setUsuarioNomeDeUsuario(String usuarioNomeDeUsuario) {
        this.usuarioNomeDeUsuario = usuarioNomeDeUsuario;
    }

    public Long getColetorId() {
        return coletorId;
    }

    public void setColetorId(Long coletorId) {
        this.coletorId = coletorId;
    }

    public String getColetorNomeDeUsuario() {
        return coletorNomeDeUsuario;
    }

    public void setColetorNomeDeUsuario(String coletorNomeDeUsuario) {
        this.coletorNomeDeUsuario = coletorNomeDeUsuario;
    }
}
