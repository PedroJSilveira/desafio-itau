package com.dev.desafio_itau.transacoes.services.interfaces;

import com.dev.desafio_itau.transacoes.entities.dtos.Estatisticas;
import com.dev.desafio_itau.transacoes.entities.dtos.Transacao;
import com.dev.desafio_itau.transacoes.entities.dtos.TransacaoCreate;

/**
 * The Class TransacaoService
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */


public interface TransacaoService {

    Transacao create(TransacaoCreate transacaoDto);

    void delete();

    Estatisticas findAllStatistics();
}
