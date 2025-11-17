package br.com.joingreen.dto;

import br.com.joingreen.entity.EstadoMaterial;
import br.com.joingreen.entity.TipoMaterial;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class ItemValidadoDTO {

    private TipoMaterial tipo;

    @JsonProperty("quantidadeValidada_kg")
    private BigDecimal quantidadeValidadaKg;

    private EstadoMaterial estado;

    public ItemValidadoDTO() {
    }

    public TipoMaterial getTipo() {
        return tipo;
    }

    public void setTipo(TipoMaterial tipo) {
        this.tipo = tipo;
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
