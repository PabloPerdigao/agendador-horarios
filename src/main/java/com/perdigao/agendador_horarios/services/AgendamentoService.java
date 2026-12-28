
package com.perdigao.agendador_horarios.services;

import com.perdigao.agendador_horarios.dto.AgendamentoRequestDTO;
import com.perdigao.agendador_horarios.dto.AgendamentoResponseDTO;
import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;
import com.perdigao.agendador_horarios.infrastructure.entity.Procedimento;
import com.perdigao.agendador_horarios.infrastructure.repository.AgendamentoRepository;
import com.perdigao.agendador_horarios.infrastructure.repository.ProcedimentoRepository;
import com.perdigao.agendador_horarios.mapper.AgendamentoMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ProcedimentoRepository procedimentoRepository;
    private final AgendamentoMapper agendamentoMapper;


    // calcula termino atendimento
    private LocalDateTime calcularHorarioFim(
            LocalDateTime inicio,
            Procedimento procedimento
    ) {
        return inicio.plusMinutes(procedimento.getDuracaoMinutos());
    }


    // verifica conflitos de horario por profissional ou cliente
    private void validarDisponibilidade(
            AgendamentoRequestDTO dto,
            LocalDateTime inicio,
            LocalDateTime fim,
            Long idExcluir
    ) {

        boolean existeConflito =
                agendamentoRepository.existeConflitoHorario(
                        inicio,
                        fim,
                        dto.profissional(),
                        dto.cliente(),
                        idExcluir
                );

        if (existeConflito) {
            throw new IllegalStateException(
                    "O profissional ou cliente já possui um agendamento nesse intervalo."
            );
        }
    }


    // CREATE
    @Transactional
    public AgendamentoResponseDTO salvarAgendamento(
            AgendamentoRequestDTO dto
    ) {

        // busca o procedimento por id
        Procedimento procedimento =
                procedimentoRepository.findById(dto.procedimentoId())
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Procedimento não encontrado."
                                )
                        );


        LocalDateTime inicio = dto.dataHoraAgendamento();

        LocalDateTime fim =
                calcularHorarioFim(inicio, procedimento);

        validarDisponibilidade(dto, inicio, fim, null);

        Agendamento agendamento =
                agendamentoMapper.toEntity(dto);

        agendamento.setProcedimento(procedimento);
        agendamento.setDataHoraFim(fim);

        Agendamento salvo =
                agendamentoRepository.save(agendamento);

        return agendamentoMapper.toResponseDTO(salvo);
    }


    // DELETE
    @Transactional
    public void deletarAgendamento(Long id) {

        if (!agendamentoRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "Agendamento não encontrado."
            );
        }

        agendamentoRepository.deleteById(id);
    }


    // READ
    public List<AgendamentoResponseDTO> buscarAgendamentosDia(
            LocalDate data
    ) {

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

        Agendamento agendamento =
                agendamentoRepository.findById(id)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Agendamento não encontrado."
                                )
                        );

        Procedimento procedimento =
                procedimentoRepository.findById(dto.procedimentoId())
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Procedimento não encontrado."
                                )
                        );


        LocalDateTime inicio = dto.dataHoraAgendamento();

        LocalDateTime fim =
                calcularHorarioFim(inicio, procedimento);

        validarDisponibilidade(dto, inicio, fim, id);

        agendamentoMapper.updateEntityFromDTO(
                dto,
                agendamento
        );

        agendamento.setProcedimento(procedimento);
        agendamento.setDataHoraFim(fim);

        Agendamento atualizado =
                agendamentoRepository.save(agendamento);

        return agendamentoMapper.toResponseDTO(atualizado);
    }
}
