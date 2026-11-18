package com.desafios.desafioItau.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class TransacaoReq {

    @NotNull(message = "O valor deve ser maior que 0")
    @Positive(message = "O valor deve ser mairo que 0")
    private BigDecimal valor;

    @NotNull(message = "O hora não deve ser nula")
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

