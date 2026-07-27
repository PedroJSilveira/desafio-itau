package com.dev.desafio_itau.transacoes.entities.dtos;

import com.dev.desafio_itau.transacoes.entities.entity.TransacaoEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * The Class Transacao
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

public record Transacao (

        UUID id,

        BigDecimal valor,

        LocalDateTime dataHora
){
    public static Transacao of(final TransacaoEntity entitySaved) {
        return new Transacao(
                entitySaved.getId(),
                entitySaved.getValor(),
                entitySaved.getDataHora()
        );
    }
}
