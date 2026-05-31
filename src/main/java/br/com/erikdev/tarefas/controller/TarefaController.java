package br.com.erikdev.tarefas.controller;

import br.com.erikdev.tarefas.database.model.TarefaEntity;
import br.com.erikdev.tarefas.dto.TarefaDto;
import br.com.erikdev.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/tarefa")
@RequiredArgsConstructor
@Validated
public class TarefaController {

    private final TarefaService tarefaService;

    @GetMapping
    public ResponseEntity<List<TarefaEntity>> getAllDisciplinas() {
        List<TarefaEntity> tarefa = tarefaService.listarTodasTarefa();
        return ResponseEntity.status(HttpStatus.OK).body(tarefa);
    }

    @PostMapping
    public ResponseEntity<TarefaEntity> criarDisciplina(@Valid @RequestBody TarefaDto dto) throws Exception {
        TarefaEntity tarefa = tarefaService.criarTarefa(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefa);
    }

}
