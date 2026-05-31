package br.com.erikdev.tarefas.service;

import br.com.erikdev.tarefas.database.model.DisciplinaEntity;
import br.com.erikdev.tarefas.database.model.TarefaEntity;
import br.com.erikdev.tarefas.database.repository.IDisciplinaRepository;
import br.com.erikdev.tarefas.database.repository.ITarefaRepository;
import br.com.erikdev.tarefas.dto.TarefaDto;
import br.com.erikdev.tarefas.enums.TarefaEnums;
import br.com.erikdev.tarefas.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final ITarefaRepository tarefaRepository;
    private final IDisciplinaRepository disciplinaRepository;

    public TarefaEntity criarTarefa(TarefaDto dto) throws Exception {
        DisciplinaEntity disciplina = disciplinaRepository.findById(dto.disciplinaId())
                .orElseThrow(() -> new NotFoundException("Id disciplina errado"));

        TarefaEntity criar = TarefaEntity.builder()
                .disciplina(disciplina)
                .titulo(dto.titulo())
                .descricao(dto.descricao())
                .status(TarefaEnums.PENDENTE)
                .dataEntrega(dto.dataEntrega())
                .build();

        return tarefaRepository.save(criar);
    }

    public List<TarefaEntity> listarTodasTarefa() {
        return tarefaRepository.findAll();
    }

}
