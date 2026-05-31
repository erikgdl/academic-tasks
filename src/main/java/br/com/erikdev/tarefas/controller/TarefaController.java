package br.com.erikdev.tarefas.controller;

import br.com.erikdev.tarefas.database.model.TarefaEntity;
import br.com.erikdev.tarefas.dto.AtualizarTarefaDto;
import br.com.erikdev.tarefas.dto.TarefaDto;
import br.com.erikdev.tarefas.exception.NotFoundException;
import br.com.erikdev.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/tarefa")
@RequiredArgsConstructor
@Validated
public class TarefaController {

    private final TarefaService tarefaService;

    @GetMapping
    public ResponseEntity<List<TarefaEntity>> getAllTarefas() {
        List<TarefaEntity> tarefa = tarefaService.listarTodasTarefa();
        return ResponseEntity.status(HttpStatus.OK).body(tarefa);
    }

    @PostMapping
    public ResponseEntity<TarefaEntity> criarTarefa(@Valid @RequestBody TarefaDto dto) throws Exception {
        TarefaEntity tarefa = tarefaService.criarTarefa(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefa);
    }

    @GetMapping("/pendente")
    public ResponseEntity<List<TarefaEntity>> getAllPendenteTarefa() {
        List<TarefaEntity> tarefa = tarefaService.getAllPendentesTarefa();
        return ResponseEntity.status(HttpStatus.OK).body(tarefa);
    }

    @GetMapping("/andamento")
    public ResponseEntity<List<TarefaEntity>> getAllAndamentoTarefa() {
        List<TarefaEntity> tarefa = tarefaService.getAllAndamentoTarefa();
        return ResponseEntity.status(HttpStatus.OK).body(tarefa);
    }

    @GetMapping("/concluido")
    public ResponseEntity<List<TarefaEntity>> getAllConcluidoTarefa() {
        List<TarefaEntity> tarefa = tarefaService.getAllConcluidoTarefa();
        return ResponseEntity.status(HttpStatus.OK).body(tarefa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaEntity> atualizarTarefa(@PathVariable UUID id,
                                                       @RequestBody @Valid AtualizarTarefaDto dto) throws NotFoundException {
        TarefaEntity tarefa = tarefaService.atualizarTarefa(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(tarefa);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TarefaEntity> atualizarStatus(@PathVariable UUID id) throws NotFoundException {
        TarefaEntity tarefa = tarefaService.atualizarStatusTarefa(id);
        return ResponseEntity.status(HttpStatus.OK).body(tarefa);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable UUID id) throws NotFoundException {
        tarefaService.excluirTarefa(id);
        return ResponseEntity.noContent().build();
    }

}
