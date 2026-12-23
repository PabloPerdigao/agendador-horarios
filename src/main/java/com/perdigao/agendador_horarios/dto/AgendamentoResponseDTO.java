package com.perdigao.agendador_horarios.dto;

import java.time.LocalDateTime;

public record AgendamentoResponseDTO(
        Long id,
        String procedimento,
        String profissional,
        LocalDateTime dataHoraAgendamento,
        String cliente,
        String contatoCliente,
        LocalDateTime dataInsercao
) {

}
