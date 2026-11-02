package com.desafios.desafioItau.mapper;

import com.desafios.desafioItau.dto.TransacaoReq;
import com.desafios.desafioItau.dto.TransacaoRes;

import java.util.List;

public class TransacaoMapper {

    public static TransacaoRes toTransacaoRes(TransacaoReq req){

        TransacaoRes transacaoRes = new TransacaoRes(
                req.getValor(),
                req.getDataHora()
        );

        return transacaoRes;
    }

    public static List<TransacaoRes> toListTransacaoRes(List<TransacaoReq> req){

            return req.stream()
                    .map(x-> new TransacaoRes(
                            x.getValor(),
                            x.getDataHora()
                    )).toList();
        }

}
