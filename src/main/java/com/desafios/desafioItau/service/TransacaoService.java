package com.desafios.desafioItau.service;

import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class TransacaoService {

    private TransacaoRepository transacaoRepository;

    public TransacaoService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }


    public void adicionarTransacao (TransacaoReq transacaoReq){

        if (transacaoReq.getDataHora().isAfter(OffsetDateTime.now())){
            throw new IllegalArgumentException("A data é maior que a atual..");
        }

        transacaoRepository.salvarTransacoes(transacaoReq);

    }


}
