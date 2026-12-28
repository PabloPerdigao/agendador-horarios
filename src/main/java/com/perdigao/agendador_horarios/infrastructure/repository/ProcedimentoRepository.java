package com.perdigao.agendador_horarios.infrastructure.repository;

import com.perdigao.agendador_horarios.infrastructure.entity.Procedimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcedimentoRepository
        extends JpaRepository<Procedimento, Long> {
}