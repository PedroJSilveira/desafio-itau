package com.dev.desafio_itau.transacoes.controller;

import com.dev.desafio_itau.transacoes.controller.interfaces.TransacaoController;
import com.dev.desafio_itau.transacoes.entities.dtos.Estatisticas;
import com.dev.desafio_itau.transacoes.entities.dtos.Transacao;
import com.dev.desafio_itau.transacoes.entities.dtos.TransacaoCreate;
import com.dev.desafio_itau.transacoes.services.interfaces.TransacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * The Class TransacaoControllerImpl
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

@RestController
@RequiredArgsConstructor
public class TransacaoControllerImpl implements TransacaoController {

    private final TransacaoService transacaoService;

    @Override
    public ResponseEntity<Transacao> create(final TransacaoCreate transacaoDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transacaoService.create(transacaoDto));
    }

    @Override
    public ResponseEntity<Void> delete() {
        transacaoService.delete();
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @Override
    public ResponseEntity<Estatisticas> findAllStatistics() {
        return ResponseEntity.status(HttpStatus.OK).body(transacaoService.findAllStatistics());
    }

}
