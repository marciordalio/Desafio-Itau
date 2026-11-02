package com.desafios.desafioItau.mapper;

import com.desafios.desafioItau.dto.EstatiscaRes;

import java.util.List;

public class EstatisticaMapper {


    public static List<EstatiscaRes> toListEstatisticaRes(List<EstatiscaRes> req){

        return req.stream()
                .map(x-> new EstatiscaRes(
                        x.getCount(),
                        x.getSum(),
                        x.getAvg(),
                        x.getMin(),
                        x.getMax())
                ).toList();

    }

}
