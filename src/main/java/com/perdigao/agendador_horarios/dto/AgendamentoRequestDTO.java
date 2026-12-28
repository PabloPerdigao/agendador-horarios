package com.perdigao.agendador_horarios.dto;

import java.time.LocalDateTime;

public record AgendamentoRequestDTO(
        String cliente,
        String contatoCliente,
        String profissional,
        Long procedimentoId,
        LocalDateTime dataHoraAgendamento
) {

}
