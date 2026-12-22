package com.perdigao.agendador_horarios.infrastructure.repository;

import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {


    Agendamento findByProcedimentoAndDataHoraAgendamentoBetween(
            String procedimento,
            LocalDateTime dataHoraInicio,
            LocalDateTime dataHoraFinal
    );

    @Transactional
    void deleteByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);

    // busca se tem cliente agendado sobre intervalo marcado
    List<Agendamento> findByDataHoraAgendamentoBetween(LocalDateTime dataHoraInicial, LocalDateTime dataHoraFinal);

    // busca agendamento por hora gendada ou cleinte
    Agendamento findByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);


}
