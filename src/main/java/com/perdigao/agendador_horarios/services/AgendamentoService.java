package com.perdigao.agendador_horarios.services;

import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;
import com.perdigao.agendador_horarios.infrastructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor // contrutor que permite DI
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository; // injeção de dependência

    public Agendamento salvarAgendamento(Agendamento agendamento) {


        LocalDateTime horaAgendamento = agendamento.getDataHoraAgendamento();
        LocalDateTime horaFim = agendamento.getDataHoraAgendamento().plusMinutes(30);

        Agendamento agendados = agendamentoRepository.findByProcedimentoAndDataHoraAgendamentoBetween(
                agendamento.getProcedimento(),
                horaAgendamento,
                horaFim

        );

        if (Objects.nonNull(agendados)) {
            throw new RuntimeException("Horário já está preenchido");
        }
        return agendamentoRepository.save(agendamento);

    }

    public  void deletarAgendamento(LocalDateTime dataHoraAgendamento, String cliente) {

        agendamentoRepository.deleteByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

    }

    public List<Agendamento> buscarAgendamentosDia(LocalDate data) {
        LocalDateTime primeiraHoraDia = data.atStartOfDay();
        LocalDateTime ultimaHoraDia = primeiraHoraDia.plusDays(1).toLocalDate().atStartOfDay();

        return agendamentoRepository.findByDataHoraAgendamentoBetween(primeiraHoraDia, ultimaHoraDia);
    }

    public Agendamento alterarAgendamento(Agendamento agendamento, String cliente, LocalDateTime dataHoraAgendamento) {

        Agendamento agendamentoExistente = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

        if (Objects.isNull(agendamentoExistente)) {
            throw new RuntimeException("Horário não está preenchido");
        }

        agendamentoExistente.setProcedimento(agendamento.getProcedimento());
        agendamentoExistente.setProfissional(agendamento.getProfissional());
        agendamentoExistente.setDataHoraAgendamento(agendamento.getDataHoraAgendamento());
        agendamentoExistente.setCliente(agendamento.getCliente());
        agendamentoExistente.setContatoCliente(agendamento.getContatoCliente());

        return agendamentoRepository.save(agendamento);
    }



}
