package dev.java10x.ItauChallenge.Estatisticas;

import org.springframework.boot.context.properties.ConfigurationProperties;



@ConfigurationProperties(prefix = "estatistica")
public record EstatisticaProperties(Integer segundos) {


}