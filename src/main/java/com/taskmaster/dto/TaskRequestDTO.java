package com.taskmaster.dto;

import com.taskmaster.enums.Prioridade;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class TaskRequestDTO {

    @NotBlank(message = "Título obrigatório")
    private String titulo;

    private String descricao;

    @NotBlank(message = "Categoria obrigatória")
    private String categoria;

    @NotNull(message = "Prioridade obrigatória")
    private Prioridade prioridade;

    @NotNull(message = "Data limite obrigatória")
    private LocalDate dataLimite;
}