package com.desafios.desafioItau.service;

import com.desafios.desafioItau.dto.TransacaoReq;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class TransacaoService {

    public void validacoes (TransacaoReq transacaoReq){

        if (transacaoReq.getDataHora().isAfter(OffsetDateTime.now())){
            throw new IllegalArgumentException("A data é maior que a atual..");
        }

    }

}
