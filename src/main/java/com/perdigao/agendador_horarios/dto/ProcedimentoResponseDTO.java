package com.perdigao.agendador_horarios.dto;

public record ProcedimentoResponseDTO(
        Long id,
        String nome,
        Integer duracaoMinutos,
        Boolean ativo
) {
}