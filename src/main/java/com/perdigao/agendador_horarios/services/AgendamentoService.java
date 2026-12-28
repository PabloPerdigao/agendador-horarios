package com.perdigao.agendador_horarios.services;

import com.perdigao.agendador_horarios.dto.AgendamentoRequestDTO;
import com.perdigao.agendador_horarios.dto.AgendamentoResponseDTO;
import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;
import com.perdigao.agendador_horarios.infrastructure.repository.AgendamentoRepository;
import com.perdigao.agendador_horarios.mapper.AgendamentoMapper;
import jakarta.transaction.Transactional;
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

    private static final long DURACAO_AGENDAMENTO_MINUTOS = 30;

//     verifica no intervalo se possui agendamento para o profissional ou cliente
    private void validarDisponibilidade(
            AgendamentoRequestDTO dto,
            Long idExcluir
    ) {

        LocalDateTime inicio =
                dto.dataHoraAgendamento();

        LocalDateTime fim =
                inicio.plusMinutes(DURACAO_AGENDAMENTO_MINUTOS);

        LocalDateTime inicioBusca =
                inicio.minusMinutes(DURACAO_AGENDAMENTO_MINUTOS);

        boolean existeConflito =
                agendamentoRepository.existeConflitoHorario(
                        inicioBusca,
                        fim,
                        dto.profissional(),
                        dto.cliente(),
                        idExcluir
                );

        if (existeConflito) {
            throw new IllegalStateException(
                    "O profissional ou cliente já possui "
                            + "um agendamento nesse intervalo."
            );
        }
    }

    // CREATE
    @Transactional
    public AgendamentoResponseDTO salvarAgendamento(
            AgendamentoRequestDTO dto
    ) {

        validarDisponibilidade(dto, null);

        Agendamento agendamento =
                agendamentoMapper.toEntity(dto);

        Agendamento salvo =
                agendamentoRepository.save(agendamento);

        return agendamentoMapper.toResponseDTO(salvo);
    }


    // DELETE
    @Transactional
    public void deletarAgendamento(Long id) {
        if (!agendamentoRepository.existsById(id)) {
            throw new IllegalArgumentException("Agendamento não encontrado.");
        }

        agendamentoRepository.deleteById(id);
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
    @Transactional
    public AgendamentoResponseDTO alterarAgendamento(
            Long id,
            AgendamentoRequestDTO dto
    ) {

        Agendamento agenda =
                agendamentoRepository.findById(id)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Agendamento não encontrado."
                                )
                        );

        validarDisponibilidade(dto, id);

        agendamentoMapper.updateEntityFromDTO(
                dto,
                agenda
        );

        Agendamento atualizado =
                agendamentoRepository.save(agenda);

        return agendamentoMapper.toResponseDTO(atualizado);
    }


}
