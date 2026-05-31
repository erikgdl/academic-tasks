package br.com.erikdev.tarefas.dto;

import jakarta.validation.constraints.NotBlank;

public record DisciplinaDto(
        @NotBlank
        String nome,
        @NotBlank
        String nomeProfessor) {
}
