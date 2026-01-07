package com.thawanlc.miniagendamento.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.thawanlc.miniagendamento.model.StatusAgendamento;

public record AgendamentoResponse(
    Long id,
    String nomeCliente,
    LocalDate dataAgendamento,
    String servico,
    StatusAgendamento status,
    LocalDateTime ultimaAtualizacao
) {
    
}
