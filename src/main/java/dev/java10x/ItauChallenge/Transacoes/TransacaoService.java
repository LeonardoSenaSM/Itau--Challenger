package dev.java10x.ItauChallenge.Transacoes;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class TransacaoService {

    public void validarTransacao(TransacaoRequest transacaoRequest){

        /// Valor Maior ou igual a 0
        if (transacaoRequest.getValor().compareTo(BigDecimal.ZERO) < 0 ){
            throw new IllegalArgumentException("Erro:Isso e uma transação invalida, transações devem ter valor maior que 0.");
        }

        /// Data Menor ou Igual a Data de Hoje
        if(transacaoRequest.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Erro:Data e hora são erradas.");
        }

        /// Data Presente(Body não pode ser vazio)
        if (transacaoRequest.getValor() == null){
            throw new IllegalArgumentException("Erro: A transação não pode ser Vazio.");
        }

        ///Hora Presente
        if (transacaoRequest.getDataHora() == null){
            throw new IllegalArgumentException("Erro: Nenhuma Hora foi registrada.");
        }
    }
}
