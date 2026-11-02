package com.desafios.desafioItau.repository;

import com.desafios.desafioItau.EstatisticaProperties;
import com.desafios.desafioItau.mapper.TransacaoMapper;
import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.dto.TransacaoRes;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {

    List<TransacaoReq> listaDeTransacoes = new ArrayList<>();
    EstatisticaProperties estatisticaProperties;

    public TransacaoRepository(EstatisticaProperties estatisticaProperties) {
        this.estatisticaProperties = estatisticaProperties;
    }

    public void salvarTransacoes(TransacaoReq transacaoReq){
        listaDeTransacoes.add(transacaoReq);
    }

    public void deletarTodasTransacoes(){
        listaDeTransacoes.clear();
    }


    public List<TransacaoRes> listarTransacoes(){
        return TransacaoMapper.toListTransacaoRes(listaDeTransacoes);
    }

}
