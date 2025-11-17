package br.com.joingreen.dto;

import br.com.joingreen.entity.EstadoMaterial;
import br.com.joingreen.entity.TipoMaterial;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ItemMaterialDTO {

    @NotNull
    private TipoMaterial tipo;

    @NotNull
    @DecimalMin(value = "1.0") // contrato: quantidade >= 1
    private BigDecimal quantidade;

    @NotNull
    private EstadoMaterial estado;

    public ItemMaterialDTO() {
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

    public EstadoMaterial getEstado() {
        return estado;
    }

    public void setEstado(EstadoMaterial estado) {
        this.estado = estado;
    }
}
