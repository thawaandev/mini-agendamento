package com.thawanlc.miniagendamento.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

public record AgendamentoUpdateRequest(
    LocalDate dataAgendamento,
    @Size(max = 100) String servico
) {
    
}
