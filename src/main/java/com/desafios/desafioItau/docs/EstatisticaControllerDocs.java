package com.desafios.desafioItau.docs;

import com.desafios.desafioItau.dto.EstatiscaRes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

@Tag(name = "Estatistica", description = "Endpoint respondaveis por realizar a o calcula de estaticas ")
public interface EstatisticaControllerDocs {

    @PostMapping
    @Operation(summary = "Criar Estatistica", description = "Mostra as estatiscas das ultimas transoções")
    @ApiResponse(
            responseCode = "201",
            description = "Criar Transação",
            content = @Content(schema = @Schema(implementation = EstatiscaRes.class))
    )
    public ResponseEntity<EstatiscaRes> obterEstatisticas();


}
