package com.perdigao.agendador_horarios.infrastructure.repository;

import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {



    // Verifica conflitos de horário
    @Query("""
    SELECT CASE WHEN COUNT(a) > 0
        THEN TRUE
        ELSE FALSE
    END
    FROM Agendamento a
    WHERE a.dataHoraAgendamento < :fimNovo
      AND a.dataHoraFim > :inicioNovo
      AND (
            a.profissional = :profissional
            OR a.cliente = :cliente
      )
      AND (
            :idExcluir IS NULL
            OR a.id <> :idExcluir
      )
""")
    boolean existeConflitoHorario(
            @Param("inicioNovo") LocalDateTime inicioNovo,
            @Param("fimNovo") LocalDateTime fimNovo,
            @Param("profissional") String profissional,
            @Param("cliente") String cliente,
            @Param("idExcluir") Long idExcluir
    );

   // exclui agendamento por horário e nome cliente
    void deleteByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);

    // busca se tem cliente agendado sobre intervalo marcado
    List<Agendamento> findByDataHoraAgendamentoBetween(LocalDateTime dataHoraInicial, LocalDateTime dataHoraFinal);

    // busca agendamento por hora agendada ou cliente
    Agendamento findByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);


}
