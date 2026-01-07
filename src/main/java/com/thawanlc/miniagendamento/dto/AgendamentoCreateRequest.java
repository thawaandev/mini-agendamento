package com.thawanlc.miniagendamento.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AgendamentoCreateRequest(
    @NotBlank @Size(max = 120) String nomeCliente,
    @NotNull LocalDate dataAgendamento,
    @NotBlank @Size(max = 100) String servico
) {
    
}
