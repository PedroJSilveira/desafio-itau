package com.dev.desafio_itau.transacoes.services;

import com.dev.desafio_itau.transacoes.entities.dtos.Estatisticas;
import com.dev.desafio_itau.transacoes.entities.dtos.Transacao;
import com.dev.desafio_itau.transacoes.entities.dtos.TransacaoCreate;
import com.dev.desafio_itau.transacoes.entities.entity.TransacaoEntity;
import com.dev.desafio_itau.transacoes.repositories.TransacaoRepository;
import com.dev.desafio_itau.transacoes.services.interfaces.TransacaoService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * The Class TransacaoServiceImpl
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

@Service
@RequiredArgsConstructor
public class TransacaoServiceImpl implements TransacaoService {

    private static final Logger log = LoggerFactory.getLogger(TransacaoServiceImpl.class);

    private final TransacaoRepository transacaoRepository;

    @Override
    public Transacao create(final TransacaoCreate transacaoDto) {
        try {

            final var entity = TransacaoEntity.from(transacaoDto);

            final var entitySaved = transacaoRepository.save(entity);

            return Transacao.of(entitySaved);

        } catch (Exception ex){
            log.error("Nao foi possivel criar a transacao {}", ex.getMessage());
            throw new RuntimeException("Nao foi possivel criar a transacao");
        }
    }

    @Override
    public void delete() {
        try {
            final var entities = transacaoRepository.findAll();

            entities.forEach(entity -> entity.setDesabilitado(true));

            transacaoRepository.saveAll(entities);

        } catch (Exception ex){
            log.error("Não foi possivel apagar as transacoes");
            throw new RuntimeException("Nao foi possivel apagar as transacoes");
        }
    }

    @Override
    public Estatisticas findAllStatistics() {
        try {
            final var now = LocalDateTime.now();
            final var initial = now.minusSeconds(60);

            return transacaoRepository.findStatistics(initial, now);
        } catch (Exception ex){
            log.error("Não foi possivel buscas as estatisticas");
            throw new RuntimeException("Nao foi possivel buscar as estatisticas");
        }
    }

}
