package br.com.erikdev.tarefas.database.repository;

import br.com.erikdev.tarefas.database.model.TarefaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ITarefaRepository extends JpaRepository<TarefaEntity, UUID> {
}
