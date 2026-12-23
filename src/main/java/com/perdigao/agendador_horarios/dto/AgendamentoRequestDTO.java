package com.perdigao.agendador_horarios.dto;

import java.time.LocalDateTime;

public record AgendamentoRequestDTO(
        String procedimento,
        String profissional,
        LocalDateTime dataHoraAgendamento,
        String cliente,
        String contatoCliente
) {

}
