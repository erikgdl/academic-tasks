package br.com.erikdev.tarefas.service;

import br.com.erikdev.tarefas.database.model.DisciplinaEntity;
import br.com.erikdev.tarefas.database.model.TarefaEntity;
import br.com.erikdev.tarefas.database.repository.IDisciplinaRepository;
import br.com.erikdev.tarefas.database.repository.ITarefaRepository;
import br.com.erikdev.tarefas.dto.AtualizarTarefaDto;
import br.com.erikdev.tarefas.dto.TarefaDto;
import br.com.erikdev.tarefas.enums.TarefaEnums;
import br.com.erikdev.tarefas.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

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

    public List<TarefaEntity> getAllPendentesTarefa() {
        return tarefaRepository.findAllByStatus(TarefaEnums.PENDENTE);
    }

    public List<TarefaEntity> getAllAndamentoTarefa() {
        return tarefaRepository.findAllByStatus(TarefaEnums.EM_ANDAMENTO);
    }

    public List<TarefaEntity> getAllConcluidoTarefa() {
        return tarefaRepository.findAllByStatus(TarefaEnums.CONCLUIDO);
    }

    public TarefaEntity atualizarTarefa(UUID id, AtualizarTarefaDto dto) throws NotFoundException {
        TarefaEntity tarefaAtualiza = tarefaRepository.findById(id)
                .orElseThrow(() -> new  NotFoundException("Id tarefa errado"));

        tarefaAtualiza.setTitulo(dto.titulo());
        tarefaAtualiza.setDescricao(dto.descricao());
        tarefaAtualiza.setDataEntrega(dto.dataEntrega());
        return tarefaRepository.save(tarefaAtualiza);
    }

    public TarefaEntity atualizarStatusTarefa(UUID id) throws NotFoundException {
        TarefaEntity tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new  NotFoundException("Id tarefa errado"));

        if (tarefa.getStatus() == TarefaEnums.PENDENTE) {
            tarefa.setStatus(TarefaEnums.EM_ANDAMENTO);
            return tarefaRepository.save(tarefa);
        }

        tarefa.setStatus(TarefaEnums.CONCLUIDO);
        return tarefaRepository.save(tarefa);
    }

    @Transactional(rollbackFor = Exception.class)
    public void excluirTarefa(UUID id) throws NotFoundException {
        if (!tarefaRepository.existsById(id)) {
            throw new NotFoundException("não existe tarefa com esse ID: " + id);
        }
        tarefaRepository.deleteById(id);
    }
}
