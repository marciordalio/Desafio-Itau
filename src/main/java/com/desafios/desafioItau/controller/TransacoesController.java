package com.desafios.desafioItau.controller;
import com.desafios.desafioItau.docs.TransacoesControllerDocs;
import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.repository.TransacaoRepository;
import com.desafios.desafioItau.service.TransacaoService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/transacao",
produces = MediaType.APPLICATION_JSON_VALUE)
public class TransacoesController implements TransacoesControllerDocs {

    private TransacaoService transacaoService;
    private TransacaoRepository transacaoRepository;
    private static final Logger log = LoggerFactory.getLogger(TransacoesController.class);

    public TransacoesController(TransacaoService transacaoService, TransacaoRepository transacaoRepository) {
        this.transacaoService = transacaoService;
        this.transacaoRepository = transacaoRepository;
    }

    @PostMapping
    public ResponseEntity<String> adicionar(@Valid @RequestBody TransacaoReq req){
        log.info("Enviando requisição");

        try {
            transacaoService.adicionarTransacao(req);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Adicionado Com sucesso!");

        }catch (IllegalArgumentException illegalArgumentException){
            log.error("Transação rejeitada: {}", illegalArgumentException.getMessage());
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_CONTENT)
                    .body(illegalArgumentException.getMessage());
        } catch (Exception exception) {
            log.error("Erro no servidor");
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(exception.getMessage());
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarTodasTransacoes(){
        log.info("Deletando treansações ");
        transacaoRepository.deletarTodasTransacoes();
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
