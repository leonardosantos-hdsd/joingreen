package br.com.joingreen.dto;

import br.com.joingreen.entity.StatusSolicitacao;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class FiltroSolicitacoesDTO {

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate data;

    private StatusSolicitacao status;

    public FiltroSolicitacoesDTO() {
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }

    public void setStatus(StatusSolicitacao status) {
        this.status = status;
    }
}
