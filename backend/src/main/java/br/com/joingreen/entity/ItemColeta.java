package br.com.joingreen.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "itens_coleta")
public class ItemColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoMaterial tipo;

    // quantidade informada pelo usuário residencial
    @Column(name = "quantidade_estimada_kg", precision = 10, scale = 2, nullable = false)
    private BigDecimal quantidadeEstimadaKg;

    // quantidade ajustada pelo coletor (pode ser null até validacao)
    @Column(name = "quantidade_validada_kg", precision = 10, scale = 2)
    private BigDecimal quantidadeValidadaKg;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoMaterial estado;

    @ManyToOne(optional = false)
    @JoinColumn(name = "solicitacao_id", nullable = false)
    private SolicitacaoColeta solicitacao;

    // construtores, getters e setters

    public ItemColeta() {
    }

    public Long getId() {
        return id;
    }

    public TipoMaterial getTipo() {
        return tipo;
    }

    public void setTipo(TipoMaterial tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getQuantidadeEstimadaKg() {
        return quantidadeEstimadaKg;
    }

    public void setQuantidadeEstimadaKg(BigDecimal quantidadeEstimadaKg) {
        this.quantidadeEstimadaKg = quantidadeEstimadaKg;
    }

    public BigDecimal getQuantidadeValidadaKg() {
        return quantidadeValidadaKg;
    }

    public void setQuantidadeValidadaKg(BigDecimal quantidadeValidadaKg) {
        this.quantidadeValidadaKg = quantidadeValidadaKg;
    }

    public EstadoMaterial getEstado() {
        return estado;
    }

    public void setEstado(EstadoMaterial estado) {
        this.estado = estado;
    }

    public SolicitacaoColeta getSolicitacao() {
        return solicitacao;
    }

    public void setSolicitacao(SolicitacaoColeta solicitacao) {
        this.solicitacao = solicitacao;
    }
}
