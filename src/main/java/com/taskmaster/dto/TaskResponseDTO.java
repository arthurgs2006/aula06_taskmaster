package com.taskmaster.dto;

import com.taskmaster.enums.Prioridade;
import com.taskmaster.enums.StatusTarefa;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class TaskResponseDTO {

    private Long id;

    private String titulo;

    private String descricao;

    private String categoria;

    private Prioridade prioridade;

    private StatusTarefa status;

    private LocalDate dataLimite;
}