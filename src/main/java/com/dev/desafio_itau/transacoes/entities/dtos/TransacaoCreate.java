package com.dev.desafio_itau.transacoes.entities.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * The Class TransacaoCreate
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

public record TransacaoCreate(

        @NotNull(message = "O campo valor é obrigatório.")
        @PositiveOrZero(message = "O valor deve ser igual/maior do que zero.")
        BigDecimal valor,

        @NotNull(message = "O campo dataHora é obrigatório.")
        @PastOrPresent(message = "O campo de data e hora precisa estar no passado.")
        LocalDateTime dataHora
) {
}
