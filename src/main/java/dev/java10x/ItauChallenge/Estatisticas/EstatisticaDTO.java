package dev.java10x.ItauChallenge.Estatisticas;

import lombok.Getter;

@Getter
public class EstatisticaDTO {

    private long count;

    private Double sum;

    private Double avg;

    private Double min;

    private Double max;

    public EstatisticaDTO(long count, Double sum, Double avg, Double min, Double max) {
        this.count = count;
        this.sum = sum;
        this.avg = avg;
        this.min = min;
        this.max = max;
    }
}
