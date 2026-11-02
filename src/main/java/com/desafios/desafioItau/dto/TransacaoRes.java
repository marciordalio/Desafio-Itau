package com.desafios.desafioItau.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class TransacaoRes {

    private BigDecimal valor;
    private OffsetDateTime dataHora;

    public TransacaoRes() {
    }

    public TransacaoRes(BigDecimal valor, OffsetDateTime dataHora) {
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
