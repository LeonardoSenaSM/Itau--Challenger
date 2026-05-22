package dev.java10x.ItauChallenge.Transacoes;

import dev.java10x.ItauChallenge.Estatisticas.EstatisticaDTO;
import org.springframework.stereotype.Repository;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Repository
public class TransacaoRepository {

    List<TransacaoRequest>listadeTrasacoes = new ArrayList<>();

    ///salvar dados em list
    public void salvarDados(TransacaoRequest transacaoRequest){
        listadeTrasacoes.add(transacaoRequest);
    }

    ///apagar todas as trasações da lista
    public void deletarDados(TransacaoRequest transacaoRequest){
         listadeTrasacoes.clear();
    }

    ///Apagar depois de 60s
    public EstatisticaDTO estatistica(OffsetDateTime inicialHora){
        if (listadeTrasacoes.isEmpty()){
            return new EstatisticaDTO(0,0.0,0.0,0.0,0.0);
        }
        final var summary = listadeTrasacoes.stream()
                .filter(transacaoRequest -> transacaoRequest.getDataHora().isAfter(inicialHora)
                        || transacaoRequest.getDataHora().isEqual(inicialHora))
                .mapToDouble(t -> t.getValor().doubleValue())
                .summaryStatistics();
        return new EstatisticaDTO(summary.getCount(), summary.getAverage(),summary.getSum(),summary.getMin(), summary.getMax());
    }

}
