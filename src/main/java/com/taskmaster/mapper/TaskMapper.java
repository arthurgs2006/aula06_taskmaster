package com.taskmaster.mapper;

import com.taskmaster.dto.TaskResponseDTO;
import com.taskmaster.entity.Task;

public class TaskMapper {

    public static TaskResponseDTO toDTO(Task task) {

        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTitulo(task.getTitulo());
        dto.setDescricao(task.getDescricao());
        dto.setCategoria(task.getCategoria());
        dto.setPrioridade(task.getPrioridade());
        dto.setStatus(task.getStatus());
        dto.setDataLimite(task.getDataLimite());

        return dto;
    }
}