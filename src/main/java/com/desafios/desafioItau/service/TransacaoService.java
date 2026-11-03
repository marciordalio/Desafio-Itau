package com.desafios.desafioItau.service;

import com.desafios.desafioItau.EstatisticaProperties;
import com.desafios.desafioItau.dto.EstatiscaRes;
import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.dto.TransacaoRes;
import com.desafios.desafioItau.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class TransacaoService {

    private TransacaoRepository transacaoRepository;
    EstatisticaProperties estatisticaProperties;


    public TransacaoService(TransacaoRepository transacaoRepository, EstatisticaProperties estatisticaProperties) {
        this.transacaoRepository = transacaoRepository;
        this.estatisticaProperties = estatisticaProperties;
    }



    public void adicionarTransacao (TransacaoReq transacaoReq){

        if (transacaoReq.getDataHora().isAfter(OffsetDateTime.now())){
            throw new IllegalArgumentException("A data é maior que a atual..");
        }

        transacaoRepository.salvarTransacoes(transacaoReq);

    }

    public void deletarTodasTransacoes(){
        transacaoRepository.deletarTodasTransacoes();
    }

    public EstatiscaRes gerarEstasticas(OffsetDateTime horaAtual){

        List<TransacaoRes> listTransacoesRes = transacaoRepository.listarTransacoes();
        EstatiscaRes estatiscaRes = new EstatiscaRes();

        final var filtradas = listTransacoesRes
                .stream()
                .filter(x-> !x.getDataHora().isBefore(horaAtual))
                .map(TransacaoRes::getValor)
                .toList();

        if (filtradas.isEmpty()){
            return new EstatiscaRes(0,0.0,0.0,0.0,0.0);
        }

            final var soma = filtradas.stream().reduce(BigDecimal.ZERO, (a, b) -> a.add(b)); //a acumulador 0 + 10 = 10 + 20 = 30
            final var avg = soma.divide(BigDecimal.valueOf(filtradas.size()), MathContext.DECIMAL128);
            estatiscaRes.setCount(filtradas.size());
            estatiscaRes.setSum(soma.doubleValue());
            estatiscaRes.setAvg(avg.doubleValue());
            estatiscaRes.setMin(Collections.min(filtradas).doubleValue());
            estatiscaRes.setMax(Collections.max(filtradas).doubleValue());


        return estatiscaRes;
    }


}
