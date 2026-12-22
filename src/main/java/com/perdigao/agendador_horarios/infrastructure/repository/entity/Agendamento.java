package com.perdigao.agendador_horarios.infrastructure.repository.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "agendamento")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String procedimento;

    private String profissional;

    private LocalDateTime dataHoraAgendamento;

    private String cliente;

    private String contatoCliente;

    private LocalDateTime dataInsercao = LocalDateTime.now();

}
