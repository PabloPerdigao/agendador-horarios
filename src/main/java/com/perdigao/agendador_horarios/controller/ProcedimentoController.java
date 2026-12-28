package com.perdigao.agendador_horarios.controller;

import com.perdigao.agendador_horarios.dto.ProcedimentoRequestDTO;
import com.perdigao.agendador_horarios.dto.ProcedimentoResponseDTO;
import com.perdigao.agendador_horarios.services.ProcedimentoService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/procedimentos")
@RequiredArgsConstructor
public class ProcedimentoController {

    private final ProcedimentoService procedimentoService;

    // CREATE
    @PostMapping
    public ResponseEntity<ProcedimentoResponseDTO> salvarProcedimento(
            @RequestBody ProcedimentoRequestDTO dto
    ) {

        ProcedimentoResponseDTO response =
                procedimentoService.salvarProcedimento(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
}