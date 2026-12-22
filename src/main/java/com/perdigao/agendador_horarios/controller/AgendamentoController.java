package com.perdigao.agendador_horarios.controller;


import com.perdigao.agendador_horarios.infrastructure.entity.Agendamento;
import com.perdigao.agendador_horarios.services.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @PostMapping // salvar
    public ResponseEntity<Agendamento> salvarAgendamento(@RequestBody Agendamento agendamento) {

        return ResponseEntity.ok().body(agendamentoService.salvarAgendamento(agendamento));
    }

    @DeleteMapping // deleta
    public ResponseEntity<Void> deletarAgendamento(
            @RequestParam String cliente,
            @RequestParam LocalDateTime dataHoraAgendamento
    ) {

        agendamentoService.deletarAgendamento(dataHoraAgendamento, cliente);
        return ResponseEntity.noContent().build();
    }

    @GetMapping  // busca
    public ResponseEntity<List<Agendamento>> buscarAgendamentosDias(@RequestParam LocalDate data) {
        return ResponseEntity.ok().body(agendamentoService.buscarAgendamentosDia(data));
    }


    @PutMapping // atualiza
    public ResponseEntity<Agendamento> alterarAgendamento(
            @RequestBody Agendamento agendamento,
            @RequestParam String cliente,
            @RequestParam LocalDateTime dataHoraAgendamento
    ) {
        return ResponseEntity.accepted().body(agendamentoService.alterarAgendamento(agendamento, cliente, dataHoraAgendamento));
    }
}
