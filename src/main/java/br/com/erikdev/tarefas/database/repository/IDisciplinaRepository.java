package br.com.erikdev.tarefas.database.repository;

import br.com.erikdev.tarefas.database.model.DisciplinaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IDisciplinaRepository extends JpaRepository<DisciplinaEntity, UUID> {
}
