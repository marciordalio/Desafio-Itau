package com.desafios.desafioItau.controller;

import com.desafios.desafioItau.EstatisticaProperties;
import com.desafios.desafioItau.dto.EstatiscaRes;
import com.desafios.desafioItau.service.TransacaoService;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;


@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {


    private EstatisticaProperties estatisticaProperties;
    private TransacaoService transacaoService;

    public EstatisticaController(EstatisticaProperties estatisticaProperties, TransacaoService transacaoService) {
        this.estatisticaProperties = estatisticaProperties;
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public ResponseEntity<EstatiscaRes> listarEstatistica (){
        final var horaAtual = OffsetDateTime
                .now()
                .minusSeconds(estatisticaProperties.segundos());

        return ResponseEntity.status(HttpStatus.OK).body(transacaoService.gerarEstasticas(horaAtual));
    }
}
