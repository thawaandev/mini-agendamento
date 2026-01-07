package com.thawanlc.miniagendamento.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.thawanlc.miniagendamento.model.Agendamento;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    boolean existsByDataAgendamento(@Param("dataAgendamento") LocalDate dataAgendamento);

}
