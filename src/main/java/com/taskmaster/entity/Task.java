package com.taskmaster.entity;

import jakarta.persistence.*;
import lombok.*;
import com.taskmaster.enums.Prioridade;
import com.taskmaster.enums.StatusTarefa;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String descricao;

    private String categoria;

    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    @Enumerated(EnumType.STRING)
    private StatusTarefa status;

    private LocalDate dataLimite;
}