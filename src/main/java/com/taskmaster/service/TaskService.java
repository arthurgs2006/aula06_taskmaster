package com.taskmaster.service;

import com.taskmaster.dto.TaskRequestDTO;
import com.taskmaster.entity.Task;
import com.taskmaster.exception.ResourceNotFoundException;
import com.taskmaster.repository.TaskRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import com.taskmaster.enums.StatusTarefa;
import java.time.LocalDate;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task criar(TaskRequestDTO dto) {

        if(dto.getDataLimite().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Data não pode ser passada"
            );
        }

        Task task = new Task();

        task.setTitulo(dto.getTitulo());
        task.setDescricao(dto.getDescricao());
        task.setCategoria(dto.getCategoria());
        task.setPrioridade(dto.getPrioridade());
        task.setStatus(StatusTarefa.PENDENTE);
        task.setDataLimite(dto.getDataLimite());

        return repository.save(task);
    }

    public Task atualizar(Long id, TaskRequestDTO dto) {

        Task task = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tarefa não encontrada"
                        ));

        task.setTitulo(dto.getTitulo());
        task.setDescricao(dto.getDescricao());
        task.setCategoria(dto.getCategoria());
        task.setPrioridade(dto.getPrioridade());
        task.setDataLimite(dto.getDataLimite());

        return repository.save(task);
    }

    public void deletar(Long id) {

        Task task = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tarefa não encontrada"
                        ));

        repository.delete(task);
    }

    public Page<Task> listar(
            String categoria,
            Pageable pageable
    ) {

        if(categoria != null) {
            return repository.findByCategoria(
                    categoria,
                    pageable
            );
        }

        return repository.findAll(pageable);
    }
}