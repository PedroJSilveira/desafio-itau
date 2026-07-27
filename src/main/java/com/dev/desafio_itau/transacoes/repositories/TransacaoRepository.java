package com.dev.desafio_itau.transacoes.repositories;

import com.dev.desafio_itau.transacoes.entities.dtos.Estatisticas;
import com.dev.desafio_itau.transacoes.entities.entity.TransacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * The Class TransacaoRepository
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

public interface TransacaoRepository extends JpaRepository<TransacaoEntity, UUID> {

    @Query("""
        SELECT new com.dev.desafio_itau.transacoes.entities.dtos.Estatisticas(
            count(t),
            sum(t.valor),
            avg(t.valor),
            min(t.valor),
            max(t.valor)
        ) FROM Transacao t
        WHERE (t.dataHora > :initial AND t.dataHora < :now)
        AND t.desabilitado = FALSE
    """)
    Estatisticas findStatistics(@Param("initial") LocalDateTime initial, @Param("now") LocalDateTime now);

}
