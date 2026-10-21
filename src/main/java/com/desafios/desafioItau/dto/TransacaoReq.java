package com.desafios.desafioItau.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class TransacaoReq {

    @NotBlank(message = "O valor deve ser maior que 0")
    @Min(value = 1, message = "O valor deve ser mairo que 0")
    private BigDecimal valor;

    @NotBlank(message = "O hora não deve ser nula")
    private OffsetDateTime dataHora;


    public TransacaoReq() {
    }

    public TransacaoReq(BigDecimal valor, OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }


    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(OffsetDateTime dataHora) {
        this.dataHora = dataHora;
    }
}

