package com.perdigao.agendador_horarios.services;

import com.perdigao.agendador_horarios.dto.AgendamentoRequestDTO;
import com.perdigao.agendador_horarios.dto.AgendamentoResponseDTO;
import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;
import com.perdigao.agendador_horarios.infrastructure.repository.AgendamentoRepository;
import com.perdigao.agendador_horarios.mapper.AgendamentoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor // contrutor que permite DI
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    private final AgendamentoMapper agendamentoMapper;

    // CREATE
    public AgendamentoResponseDTO salvarAgendamento(
            AgendamentoRequestDTO dto) {

        LocalDateTime horaAgendamento =
                dto.dataHoraAgendamento();

        LocalDateTime horaFim =
                horaAgendamento.plusMinutes(30);

        Agendamento agendados =
                agendamentoRepository
                        .findByProcedimentoAndDataHoraAgendamentoBetween(
                                dto.procedimento(),
                                horaAgendamento,
                                horaFim
                        );

        if (Objects.nonNull(agendados)) {
            throw new RuntimeException(
                    "Horário já está preenchido"
            );
        }

        Agendamento agendamento =
                agendamentoMapper.toEntity(dto);

        Agendamento salvo =
                agendamentoRepository.save(agendamento);

        return agendamentoMapper.toResponseDTO(salvo);
    }


    // DELETE
    public void deletarAgendamento(
            LocalDateTime dataHoraAgendamento,
            String cliente) {

        agendamentoRepository.deleteByDataHoraAgendamentoAndCliente(
                dataHoraAgendamento,
                cliente
        );
    }


    // READ
    public List<AgendamentoResponseDTO> buscarAgendamentosDia(
            LocalDate data) {

        LocalDateTime primeiraHoraDia =
                data.atStartOfDay();

        LocalDateTime ultimaHoraDia =
                data.atTime(23, 59, 59);

        List<Agendamento> agendamentos =
                agendamentoRepository.findByDataHoraAgendamentoBetween(
                        primeiraHoraDia,
                        ultimaHoraDia
                );

        return agendamentoMapper.toResponseDTOList(agendamentos);
    }


    // UPDATE
    public AgendamentoResponseDTO alterarAgendamento(
            AgendamentoRequestDTO dto,
            String cliente,
            LocalDateTime dataHoraAgendamento) {

        Agendamento agenda =
                agendamentoRepository.findByDataHoraAgendamentoAndCliente(
                        dataHoraAgendamento,
                        cliente
                );

        if (Objects.isNull(agenda)) {
            throw new RuntimeException(
                    "Horário não está preenchido"
            );
        }

        agendamentoMapper.updateEntityFromDTO(dto, agenda);

        Agendamento atualizado =
                agendamentoRepository.save(agenda);

        return agendamentoMapper.toResponseDTO(atualizado);
    }


}
