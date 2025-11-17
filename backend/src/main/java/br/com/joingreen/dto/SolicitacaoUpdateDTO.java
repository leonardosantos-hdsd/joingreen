package br.com.joingreen.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public class SolicitacaoUpdateDTO {

    @NotNull
    private Long id;

    @NotNull
    private LocalDate dataAgendada;

    private String observacao;

    @NotNull
    private List<ItemMaterialDTO> materiais;

    public SolicitacaoUpdateDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
