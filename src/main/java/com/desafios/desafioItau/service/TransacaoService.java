package com.desafios.desafioItau.service;

import com.desafios.desafioItau.EstatisticaProperties;
import com.desafios.desafioItau.dto.EstatiscaRes;
import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.dto.TransacaoRes;
import com.desafios.desafioItau.repository.TransacaoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class TransacaoService {

    private TransacaoRepository transacaoRepository;
    EstatisticaProperties estatisticaProperties;
    private static final Logger log = LoggerFactory.getLogger(TransacaoService.class);
    private long inicio;
    private long fim;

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
        log.warn("Deletando todas transações");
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
        log.warn("Gerando estatísticas com {} transações", filtradas.size());

        inicio = System.nanoTime();
            final var soma = filtradas.stream().reduce(BigDecimal.ZERO, (a, b) -> a.add(b)); //a acumulador 0 + 10 = 10 + 20 = 30
            final var avg = soma.divide(BigDecimal.valueOf(filtradas.size()), MathContext.DECIMAL128);
            estatiscaRes.setCount(filtradas.size());
            estatiscaRes.setSum(soma.doubleValue());
            estatiscaRes.setAvg(avg.doubleValue());
            estatiscaRes.setMin(Collections.min(filtradas).doubleValue());
            estatiscaRes.setMax(Collections.max(filtradas).doubleValue());
        fim = System.nanoTime();

        log.info("Estatísticas de {} transações calculadas em {} ms", filtradas.size(), fim - inicio/ 1_000_000.0);
        return estatiscaRes;

    }



}
