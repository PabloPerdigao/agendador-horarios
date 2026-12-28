package com.perdigao.agendador_horarios.services;

import com.perdigao.agendador_horarios.dto.ProcedimentoRequestDTO;
import com.perdigao.agendador_horarios.dto.ProcedimentoResponseDTO;
import com.perdigao.agendador_horarios.infrastructure.entity.Procedimento;
import com.perdigao.agendador_horarios.infrastructure.repository.ProcedimentoRepository;
import com.perdigao.agendador_horarios.mapper.ProcedimentoMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProcedimentoService {

    private final ProcedimentoRepository procedimentoRepository;
    private final ProcedimentoMapper procedimentoMapper;

    // CREATE
    @Transactional
    public ProcedimentoResponseDTO salvarProcedimento(
            ProcedimentoRequestDTO dto
    ) {

        if (dto.nome() == null || dto.nome().isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do procedimento é obrigatório."
            );
        }

        if (dto.duracaoMinutos() == null ||
                dto.duracaoMinutos() <= 0) {
            throw new IllegalArgumentException(
                    "A duração deve ser maior que zero."
            );
        }

        Procedimento procedimento =
                procedimentoMapper.toEntity(dto);

        Procedimento salvo =
                procedimentoRepository.save(procedimento);

        return procedimentoMapper.toResponseDTO(salvo);
    }
}