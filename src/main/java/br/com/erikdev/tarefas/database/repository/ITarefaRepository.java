package br.com.erikdev.tarefas.database.repository;

import br.com.erikdev.tarefas.database.model.TarefaEntity;
import br.com.erikdev.tarefas.enums.TarefaEnums;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ITarefaRepository extends JpaRepository<TarefaEntity, UUID> {

    List<TarefaEntity> findAllByStatus(TarefaEnums status);

    Optional<TarefaEntity> deleteByDisciplina_Id(UUID disciplina);
}
