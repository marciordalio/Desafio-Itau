package com.desafios.desafioItau.repository;

import com.desafios.desafioItau.dto.TransacaoReq;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {
    List<TransacaoReq> listaDeTransacoes = new ArrayList<>();

    public void salvarTransacoes(TransacaoReq transacaoReq){
        listaDeTransacoes.add(transacaoReq);
    }

}
