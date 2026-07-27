package com.dev.desafio_itau.application.exception;

import java.util.Map;

/**
 * The Class ValidationErrorResponse
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

public record ValidationErrorResponse(
        int status,

        String mensagem,

        Map<String, String> erros
) {
}
