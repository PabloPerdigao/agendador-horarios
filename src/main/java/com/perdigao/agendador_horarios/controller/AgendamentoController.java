package com.perdigao.agendador_horarios.controller;

import com.perdigao.agendador_horarios.dto.AgendamentoRequestDTO;
import com.perdigao.agendador_horarios.dto.AgendamentoResponseDTO;
import com.perdigao.agendador_horarios.services.AgendamentoService;

import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.http.HttpStatus;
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


    // CREATE
    @PostMapping
    public ResponseEntity<AgendamentoResponseDTO> salvarAgendamento(
            @RequestBody AgendamentoRequestDTO dto) {

        AgendamentoResponseDTO response =
                agendamentoService.salvarAgendamento(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAgendamento(
            @PathVariable Long id) {

        agendamentoService.deletarAgendamento(id);

        return ResponseEntity.noContent().build();
    }


    // READ
    @GetMapping
    public ResponseEntity<List<AgendamentoResponseDTO>> buscarAgendamentosDia(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate data) {

        List<AgendamentoResponseDTO> response =
                agendamentoService.buscarAgendamentosDia(data);

        return ResponseEntity.ok(response);
    }


    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<AgendamentoResponseDTO> alterarAgendamento(
            @PathVariable Long id,
            @RequestBody AgendamentoRequestDTO dto) {

        AgendamentoResponseDTO response =
                agendamentoService.alterarAgendamento(id, dto);

        return ResponseEntity.ok(response);
    }

}