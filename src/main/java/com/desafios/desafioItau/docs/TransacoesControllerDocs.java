package com.desafios.desafioItau.docs;

import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.dto.TransacaoRes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Transações", description = "Endpoint respondaveis por criar e adicionar as transacoes em uma lista assim como limpa-la")
public interface TransacoesControllerDocs {

    @PostMapping
    @Operation(summary = "Criar Transacoes", description = "Recebe uma transacao valida e adiciona")
    @ApiResponse(
            responseCode = "201",
            description = "Transação criada com sucesso",
            content = @Content(schema = @Schema(implementation = TransacaoRes.class))
    )
    ResponseEntity<String> adicionar (@Valid @RequestBody TransacaoReq req);

    @DeleteMapping
    @Operation(summary = "Deletar Transacao", description = "Delata todas as transações")
    @ApiResponse(
            responseCode = "200",
            description = "Todas transações deletadas com sucesso",
            content = @Content(schema = @Schema(implementation = TransacaoRes.class))
    )
    ResponseEntity<Void> deletarTodasTransacoes();
}
