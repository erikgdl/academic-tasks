package br.com.erikdev.tarefas.controller;

import br.com.erikdev.tarefas.database.model.DisciplinaEntity;
import br.com.erikdev.tarefas.dto.DisciplinaDto;
import br.com.erikdev.tarefas.service.DisciplinaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/disciplina")
@RequiredArgsConstructor
@Validated
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    @GetMapping
    public ResponseEntity<List<DisciplinaEntity>> getAllDisciplinas() {
        List<DisciplinaEntity> disciplina = disciplinaService.listarTodasDisciplinas();
        return ResponseEntity.status(HttpStatus.OK).body(disciplina);
    }

    @PostMapping
    public ResponseEntity<DisciplinaEntity> criarDisciplina(@Valid @RequestBody DisciplinaDto dto) {
        DisciplinaEntity disciplina = disciplinaService.criarDisciplina(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(disciplina);
    }

}
