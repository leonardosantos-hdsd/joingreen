package br.com.joingreen.dto;

import br.com.joingreen.entity.EstadoMaterial;
import br.com.joingreen.entity.TipoMaterial;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class ItemMaterialResumoDTO {

    private TipoMaterial tipo;

    // quantidade estimada (JSON: "quantidade")
    private BigDecimal quantidade;

    // quantidade validada (JSON: "quantidadeValidada_kg")
    @JsonProperty("quantidadeValidada_kg")
    private BigDecimal quantidadeValidadaKg;

    private EstadoMaterial estado;

    public ItemMaterialResumoDTO() {
    }

    public TipoMaterial getTipo() {
        return tipo;
    }

    public void setTipo(TipoMaterial tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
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
}
