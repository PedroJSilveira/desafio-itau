package com.dev.desafio_itau.transacoes.entities.entity;

import com.dev.desafio_itau.transacoes.entities.dtos.TransacaoCreate;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * The Class TransacaoEntity
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

@Entity(name = "Transacao")
@Table(name = "tb_transacao")
public class TransacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private BigDecimal valor;

    @Column(name = "data_hora")
    private LocalDateTime dataHora;

    private Boolean desabilitado = false;

    public TransacaoEntity() {
    }

    protected TransacaoEntity(
            final BigDecimal valor,
            final LocalDateTime dataHora
    ) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public static TransacaoEntity from(final TransacaoCreate transacaoDto) {
        return new TransacaoEntity(
          transacaoDto.valor(),
          transacaoDto.dataHora()
        );
    }

    public UUID getId() {
        return id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Boolean getDesabilitado() {
        return desabilitado;
    }

    public void setDesabilitado(final Boolean desabilitado) {
        this.desabilitado = desabilitado;
    }
}
