package br.com.erikdev.tarefas.service;

import br.com.erikdev.tarefas.database.model.DisciplinaEntity;
import br.com.erikdev.tarefas.database.repository.IDisciplinaRepository;
import br.com.erikdev.tarefas.database.repository.ITarefaRepository;
import br.com.erikdev.tarefas.dto.DisciplinaDto;
import br.com.erikdev.tarefas.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final ITarefaRepository tarefaRepository;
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

    public DisciplinaEntity atualizarDisciplina(UUID id, DisciplinaDto dto) throws NotFoundException {
        DisciplinaEntity disciplinaAtualiza = disciplinaRepository.findById(id)
                .orElseThrow(() -> new  NotFoundException("Id disciplina errado"));

        disciplinaAtualiza.setNome(dto.nome());
        disciplinaAtualiza.setNomeProfessor(dto.nomeProfessor());
        return disciplinaRepository.save(disciplinaAtualiza);
    }

    @Transactional(rollbackFor = Exception.class)
    public void excluirDisciplina(UUID id) throws NotFoundException {
        if (!disciplinaRepository.existsById(id)) {
            throw new NotFoundException("não existe tarefa com esse ID: " + id);
        }
        tarefaRepository.deleteByDisciplina_Id(id);
        disciplinaRepository.deleteById(id);
    }


}
