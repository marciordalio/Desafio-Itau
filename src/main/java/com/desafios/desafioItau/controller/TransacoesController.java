package com.desafios.desafioItau.controller;

import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.repository.TransacaoRepository;
import com.desafios.desafioItau.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacao")
public class TransacoesController {


    private TransacaoService transacaoService;
    private TransacaoRepository transacaoRepository;

    public TransacoesController(TransacaoService transacaoService, TransacaoRepository transacaoRepository) {
        this.transacaoService = transacaoService;
        this.transacaoRepository = transacaoRepository;
    }

    @PostMapping
    public ResponseEntity<String> adicionar(@Valid @RequestBody TransacaoReq req){

        try {

            transacaoService.adicionarTransacao(req);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Adicionado Com sucesso!");

        }catch (IllegalArgumentException illegalArgumentException){
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_CONTENT)
                    .body(illegalArgumentException.getMessage());
        } catch (Exception exception) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(exception.getMessage());
        }
    }

    @DeleteMapping
    public ResponseEntity deletarTodasTransacoes(){
        transacaoRepository.deletarTodasTransacoes();
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
