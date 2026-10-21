package com.desafios.desafioItau.controller;

import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transacao")
public class TransacoesController {


    private TransacaoService transacaoService;

    @PostMapping
    public ResponseEntity<String> adicionar(@Valid @RequestBody TransacaoReq req){

        transacaoService.validacoes(req);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Adicionado Com sucesso!");
    }
}
