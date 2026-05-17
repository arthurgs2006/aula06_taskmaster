package com.taskmaster.service;

import com.taskmaster.dto.TaskRequestDTO;
import com.taskmaster.entity.Task;
import com.taskmaster.enums.Prioridade;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest

class TaskServiceTest {

    @Autowired
    private TaskService service;

    @Test
    void deveCriarTarefa() {

        TaskRequestDTO dto = new TaskRequestDTO();

        dto.setTitulo("Teste");

        dto.setDescricao("Descrição");

        dto.setCategoria("Estudo");

        dto.setPrioridade(Prioridade.ALTA);

        dto.setDataLimite(
                LocalDate.now().plusDays(1)
        );

        Task task = service.criar(dto);

        assertNotNull(task.getId());

        assertEquals(
                "Teste",
                task.getTitulo()
        );
    }
}