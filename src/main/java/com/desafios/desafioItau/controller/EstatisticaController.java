package com.desafios.desafioItau.controller;

import com.desafios.desafioItau.EstatisticaProperties;
import com.desafios.desafioItau.docs.EstatisticaControllerDocs;
import com.desafios.desafioItau.dto.EstatiscaRes;
import com.desafios.desafioItau.service.TransacaoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/estatistica")
public class EstatisticaController implements EstatisticaControllerDocs {


    private EstatisticaProperties estatisticaProperties;
    private TransacaoService transacaoService;

    public EstatisticaController(EstatisticaProperties estatisticaProperties, TransacaoService transacaoService) {
        this.estatisticaProperties = estatisticaProperties;
        this.transacaoService = transacaoService;
    }

    private static final Logger log  = LoggerFactory.getLogger(EstatisticaController.class);

    @Value("${estatistica.segundos}")
    private int segundos;

    @GetMapping
    public ResponseEntity<EstatiscaRes> obterEstatisticas (){

        log.info("Calculando as transações dos últimos " + segundos + " segundos");

        final var horaAtual = OffsetDateTime
                .now()
                .minusSeconds(estatisticaProperties.segundos());

        return ResponseEntity.status(HttpStatus.OK).body(transacaoService.gerarEstasticas(horaAtual));
    }
}
