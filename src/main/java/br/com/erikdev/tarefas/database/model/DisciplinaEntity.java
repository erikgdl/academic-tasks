package br.com.erikdev.tarefas.database.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "disciplina")
@Entity
public class DisciplinaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, name = "nome_professor")
    private String nomeProfessor;

    @JsonIgnore
    @OneToMany(mappedBy = "disciplina",fetch = FetchType.LAZY)
    private Set<TarefaEntity> tarefas =  new HashSet<>();

}
