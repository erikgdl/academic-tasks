package br.com.erikdev.tarefas.service;

import br.com.erikdev.tarefas.database.model.DisciplinaEntity;
import br.com.erikdev.tarefas.database.repository.IDisciplinaRepository;
import br.com.erikdev.tarefas.dto.DisciplinaDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final IDisciplinaRepository disciplinaRepository;

    public DisciplinaEntity criarDisciplina(DisciplinaDto disciplinaDto) {
       return disciplinaRepository.save(DisciplinaEntity.builder()
                .nome(disciplinaDto.nome())
                .nomeProfessor(disciplinaDto.nomeProfessor())
                .build());
    }

    public List<DisciplinaEntity> listarTodasDisciplinas() {
        return disciplinaRepository.findAll();
    }

}
