package com.dev.desafio_itau.transacoes.entities.dtos;

import java.math.BigDecimal;

/**
 * The Class Estatisticas
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

public record Estatisticas (

        Long count,

        BigDecimal sum,

        Double avg,

        BigDecimal min,

        BigDecimal max
){
}
