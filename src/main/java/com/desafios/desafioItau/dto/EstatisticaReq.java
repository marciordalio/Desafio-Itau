package com.desafios.desafioItau.dto;

import jakarta.validation.constraints.PositiveOrZero;

public class EstatisticaReq {

    @PositiveOrZero(message = "count não pode ser negativo")
    private long count;

    @PositiveOrZero(message = "sum não pode ser negativo")
    private Double sum;

    @PositiveOrZero(message = "avg não pode ser negativo")
    private Double avg;

    @PositiveOrZero(message = "min não pode ser negativo")
    private Double min;

    @PositiveOrZero(message = "double não pode ser negativo")
    private Double max;

    public EstatisticaReq() {
    }

    public EstatisticaReq(long count, Double sum, Double avg, Double min, Double max) {
        this.count = count;
        this.sum = sum;
        this.avg = avg;
        this.min = min;
        this.max = max;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public Double getSum() {
        return sum;
    }

    public void setSum(Double sum) {
        this.sum = sum;
    }

    public Double getAvg() {
        return avg;
    }

    public void setAvg(Double avg) {
        this.avg = avg;
    }

    public Double getMin() {
        return min;
    }

    public void setMin(Double min) {
        this.min = min;
    }

    public Double getMax() {
        return max;
    }

    public void setMax(Double max) {
        this.max = max;
    }
}
