package com.perdigao.agendador_horarios.mapper;

import com.perdigao.agendador_horarios.dto.AgendamentoRequestDTO;
import com.perdigao.agendador_horarios.dto.AgendamentoResponseDTO;
import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;
import org.mapstruct.*;

import java.util.List;

@Mapper( componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)

public interface AgendamentoMapper {

    // RequestDTO para Etity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataInsercao", ignore = true)
    Agendamento toEntity(AgendamentoRequestDTO dto);

    // Entity para ResponseDTO
    AgendamentoResponseDTO toResponseDTO(Agendamento entity);

    // Lista entidades para lista de ResponseDTO
    List<AgendamentoResponseDTO> toResponseDTOList(
            List<Agendamento> entities
    );

    // Atualiza entidade
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataInsercao", ignore = true)
    void updateEntityFromDTO(
            AgendamentoRequestDTO dto,
            @MappingTarget Agendamento entity
    );


}
