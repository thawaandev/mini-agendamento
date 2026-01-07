package com.thawanlc.miniagendamento.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thawanlc.miniagendamento.dto.AgendamentoCreateRequest;
import com.thawanlc.miniagendamento.dto.AgendamentoResponse;
import com.thawanlc.miniagendamento.dto.AgendamentoUpdateRequest;
import com.thawanlc.miniagendamento.mapper.AgendamentoMapper;
import com.thawanlc.miniagendamento.model.Agendamento;
import com.thawanlc.miniagendamento.model.StatusAgendamento;
import com.thawanlc.miniagendamento.repository.AgendamentoRepository;

import jakarta.validation.Valid;

@Service
public class AgendamentoService {

    @Autowired
    private AgendamentoRepository agendamentoRepository;

    public AgendamentoResponse criar(@Valid AgendamentoCreateRequest request) {
        boolean conflito = agendamentoRepository.existsByDataAgendamento(request.dataAgendamento());
        if (conflito) {
            throw new IllegalArgumentException("Conflito de Agenda: Hórario já agendado.");
        }

        Agendamento agendamento = AgendamentoMapper.toEntity(request);
        agendamento = agendamentoRepository.saveAndFlush(agendamento); 
        return AgendamentoMapper.toResponse(agendamento);
    }

    public AgendamentoResponse atualizar(Long id, @Valid AgendamentoUpdateRequest request) {
        Agendamento agendamento = agendamentoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado com o ID: " + id));

        boolean conflito = agendamentoRepository.existsByDataAgendamento(request.dataAgendamento());
        if (conflito) {
            throw new IllegalArgumentException("Conflito de Agenda: Hórario já agendado.");
        }


        AgendamentoMapper.merge(agendamento, request);
        agendamento = agendamentoRepository.saveAndFlush(agendamento); 
        return AgendamentoMapper.toResponse(agendamento);
    }

    public AgendamentoResponse cancelar(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado com o ID: " + id));

        agendamento.setStatus(StatusAgendamento.CANCELADO);
        agendamento = agendamentoRepository.saveAndFlush(agendamento); 
        return AgendamentoMapper.toResponse(agendamento);
    }

    public AgendamentoResponse concluir(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado com o ID: " + id));

        agendamento.setStatus(StatusAgendamento.CONCLUIDO);
        agendamento = agendamentoRepository.saveAndFlush(agendamento); 
        return AgendamentoMapper.toResponse(agendamento);
    }

    public AgendamentoResponse buscarPorId(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado com o ID: " + id));

        return AgendamentoMapper.toResponse(agendamento);
    }
    
}
