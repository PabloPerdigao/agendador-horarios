package com.perdigao.agendador_horarios.mapper;

import com.perdigao.agendador_horarios.dto.AgendamentoRequestDTO;
import com.perdigao.agendador_horarios.dto.AgendamentoResponseDTO;
import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;

import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface AgendamentoMapper {

    // RequestDTO para Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataInsercao", ignore = true)
    @Mapping(target = "procedimento", ignore = true)
    @Mapping(target = "dataHoraFim", ignore = true)
    Agendamento toEntity(AgendamentoRequestDTO dto);


    // Entity para ResponseDTO
    @Mapping(target = "procedimento", source = "procedimento.nome")
    AgendamentoResponseDTO toResponseDTO(Agendamento entity);


    // Lista de entidades para lista de ResponseDTO
    List<AgendamentoResponseDTO> toResponseDTOList(
            List<Agendamento> entities
    );


    // Atualiza entidade existente
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataInsercao", ignore = true)
    @Mapping(target = "procedimento", ignore = true)
    @Mapping(target = "dataHoraFim", ignore = true)
    void updateEntityFromDTO(
            AgendamentoRequestDTO dto,
            @MappingTarget Agendamento entity
    );

}