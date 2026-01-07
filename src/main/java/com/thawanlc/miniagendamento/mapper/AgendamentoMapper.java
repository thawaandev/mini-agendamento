package com.thawanlc.miniagendamento.mapper;

import java.time.LocalDateTime;

import com.thawanlc.miniagendamento.dto.AgendamentoCreateRequest;
import com.thawanlc.miniagendamento.dto.AgendamentoResponse;
import com.thawanlc.miniagendamento.dto.AgendamentoUpdateRequest;
import com.thawanlc.miniagendamento.model.Agendamento;
import com.thawanlc.miniagendamento.model.StatusAgendamento;

public class AgendamentoMapper {

    public static Agendamento toEntity(AgendamentoCreateRequest dto) {
        return Agendamento.builder()
            .nomeCliente(dto.nomeCliente())
            .dataAgendamento(dto.dataAgendamento())
            .servico(dto.servico())
            .status(StatusAgendamento.AGENDADO)
            .ultimaAtualizacao(LocalDateTime.now())
            .build();
    }

    public static void merge(Agendamento entity, AgendamentoUpdateRequest req) {
        if(req.dataAgendamento() != null) {
            entity.setDataAgendamento(req.dataAgendamento());
        }
        if(req.servico() != null) {
            entity.setServico(req.servico());
        }
    }

    public static AgendamentoResponse toResponse(Agendamento e) {
        return new AgendamentoResponse(
            e.getId(),
            e.getNomeCliente(),
            e.getDataAgendamento(),
            e.getServico(),
            e.getStatus(),
            e.getUltimaAtualizacao()
        );
    }

}
