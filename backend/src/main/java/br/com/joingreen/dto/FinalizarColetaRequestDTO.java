package br.com.joingreen.dto;

import java.util.List;

public class FinalizarColetaRequestDTO {

    private List<ItemValidadoDTO> itensValidados;
    private String feedback;

    public FinalizarColetaRequestDTO() {
    }

    public List<ItemValidadoDTO> getItensValidados() {
        return itensValidados;
    }

    public void setItensValidados(List<ItemValidadoDTO> itensValidados) {
        this.itensValidados = itensValidados;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}
