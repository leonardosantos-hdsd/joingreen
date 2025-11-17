package br.com.joingreen.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public class SolicitacaoCreateDTO {

    @NotNull
    private LocalDate dataAgendada;

    private String observacao;

    @NotEmpty
    private List<ItemMaterialDTO> materiais;

    public SolicitacaoCreateDTO() {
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

    public List<ItemMaterialDTO> getMateriais() {
        return materiais;
    }

    public void setMateriais(List<ItemMaterialDTO> materiais) {
        this.materiais = materiais;
    }
}
