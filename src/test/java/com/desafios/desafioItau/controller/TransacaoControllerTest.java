package com.desafios.desafioItau.controller;

import com.desafios.desafioItau.EstatisticaProperties;
import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.repository.TransacaoRepository;
import com.desafios.desafioItau.service.TransacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(TransacaoController.class)
public class TransacaoControllerTest {

    @MockitoBean
    private TransacaoRepository transacaoRepository;

    @MockitoBean
    private EstatisticaProperties estatisticaProperties;

    @MockitoBean
    private TransacaoService transacaoService;

    @Autowired
    private MockMvc mockMvc;

    String json = """
                {"valor": 23.2, "dataHora": "2026-11-15T00:30:00.000-03:00"}
                """;

    @Test
    void deveAdicionarComSucesso() throws Exception {

        doNothing().when(transacaoService).adicionarTransacao(any(TransacaoReq.class));
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());
        verify(transacaoService).adicionarTransacao(any(TransacaoReq.class));
    }

    @Test
    void deveAdicionarComErro() throws Exception {
        doThrow(new IllegalArgumentException("Valor inválido"))
                .when(transacaoService).adicionarTransacao(any(TransacaoReq.class));

        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isUnprocessableContent());
        verify(transacaoService).adicionarTransacao(any(TransacaoReq.class));
    }

    @Test
    void deveAdicionarComErroNotFound() throws Exception {
        doThrow(new RuntimeException("Valor inválido"))
                .when(transacaoService).adicionarTransacao(any(TransacaoReq.class));

        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
        verify(transacaoService).adicionarTransacao(any(TransacaoReq.class));
    }

    @Test
    void deletarTodasTransacoes() throws Exception {
        doNothing().when(transacaoService).deletarTodasTransacoes();

        mockMvc.perform(delete("/transacao"))
                .andExpect(status().isOk());

        verify(transacaoService).deletarTodasTransacoes();
    }


}
