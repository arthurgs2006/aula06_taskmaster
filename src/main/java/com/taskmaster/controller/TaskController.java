package com.taskmaster.controller;

import com.taskmaster.dto.TaskRequestDTO;
import com.taskmaster.entity.Task;
import com.taskmaster.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/tasks")
@Tag(name = "Tasks", description = "API de gerenciamento de tarefas")

public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @Operation(summary = "Criar tarefa")
    @PostMapping
    public ResponseEntity<Task> criar(
            @Valid @RequestBody TaskRequestDTO dto
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.criar(dto));
    }

    @Operation(summary = "Atualizar tarefa")
    @PutMapping("/{id}")
    public ResponseEntity<Task> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO dto
    ) {

        return ResponseEntity.ok(
                service.atualizar(id, dto)
        );
    }

    @Operation(summary = "Excluir tarefa")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id
    ) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Listar tarefas")
    @GetMapping
    public ResponseEntity<Page<Task>> listar(

            @RequestParam(required = false)
            String categoria,

            @PageableDefault(size = 5)
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                service.listar(categoria, pageable)
        );
    }
}