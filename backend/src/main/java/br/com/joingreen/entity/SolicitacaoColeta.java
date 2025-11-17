package br.com.joingreen.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "solicitacoes_coleta")
public class SolicitacaoColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusSolicitacao status;

    @Column(name = "data_solicitacao", nullable = false)
    private LocalDateTime dataSolicitacao;

    @Column(name = "data_agendada", nullable = false)
    private LocalDate dataAgendada;

    @Column(length = 500)
    private String observacao;

    @Column(length = 500)
    private String feedback;

    // Usuário residencial que criou a solicitação
    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_residencial_id", nullable = false)
    private Usuario usuarioResidencial;

    // Coletor atribuído (pode ser null enquanto estiver disponivel)
    @ManyToOne
    @JoinColumn(name = "coletor_id")
    private Usuario coletor;

    @OneToMany(
            mappedBy = "solicitacao",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ItemColeta> itens = new ArrayList<>();

    // construtores, getters e setters

    public SolicitacaoColeta() {
    }

    public Long getId() {
        return id;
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

    public Usuario getUsuarioResidencial() {
        return usuarioResidencial;
    }

    public void setUsuarioResidencial(Usuario usuarioResidencial) {
        this.usuarioResidencial = usuarioResidencial;
    }

    public Usuario getColetor() {
        return coletor;
    }

    public void setColetor(Usuario coletor) {
        this.coletor = coletor;
    }

    public List<ItemColeta> getItens() {
        return itens;
    }

    public void setItens(List<ItemColeta> itens) {
        this.itens = itens;
    }

    // helpers para manter o lado bidirecional em sincronia
    public void adicionarItem(ItemColeta item) {
        itens.add(item);
        item.setSolicitacao(this);
    }

    public void removerItem(ItemColeta item) {
        itens.remove(item);
        item.setSolicitacao(null);
    }
}
