package dev.java10x.ItauChallenge.Estatisticas;

import dev.java10x.ItauChallenge.Transacoes.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private EstatisticaProperties estatisticaProperties;


    @GetMapping
    public ResponseEntity estatistica(){
        final var inicialhora = OffsetDateTime
                .now()
                .minusSeconds(estatisticaProperties.segundos());
        return ResponseEntity.ok(transacaoRepository.estatistica(inicialhora));
    }
}
