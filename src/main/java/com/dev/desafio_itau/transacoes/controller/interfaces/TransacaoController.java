package com.dev.desafio_itau.transacoes.controller.interfaces;

import com.dev.desafio_itau.transacoes.entities.dtos.Estatisticas;
import com.dev.desafio_itau.transacoes.entities.dtos.Transacao;
import com.dev.desafio_itau.transacoes.entities.dtos.TransacaoCreate;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * The Class TransacaoController
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

@RestController
@RequestMapping("/transacao")
public interface TransacaoController {

    @PostMapping("/create")
    @ApiResponse(responseCode = "201")
    ResponseEntity<Transacao> create(
            @RequestBody @Valid TransacaoCreate transacaoDto
    );

    @DeleteMapping("/delete")
    @ApiResponse(responseCode = "200")
    ResponseEntity<Void> delete();

    @GetMapping("/estatisticas")
    @ApiResponse(responseCode = "200")
    ResponseEntity<Estatisticas> findAllStatistics();


}
