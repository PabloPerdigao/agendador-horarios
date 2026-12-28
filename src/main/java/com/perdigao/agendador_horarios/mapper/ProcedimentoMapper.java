package com.perdigao.agendador_horarios.mapper;

import com.perdigao.agendador_horarios.dto.ProcedimentoRequestDTO;
import com.perdigao.agendador_horarios.dto.ProcedimentoResponseDTO;
import com.perdigao.agendador_horarios.infrastructure.entity.Procedimento;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface ProcedimentoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ativo", ignore = true)
    Procedimento toEntity(ProcedimentoRequestDTO dto);

    ProcedimentoResponseDTO toResponseDTO(Procedimento entity);
}