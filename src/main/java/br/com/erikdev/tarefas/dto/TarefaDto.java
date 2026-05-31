package br.com.erikdev.tarefas.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record TarefaDto(
        @NotNull
        UUID disciplinaId,
        @NotBlank
        String titulo,
        @NotBlank
        String descricao,
        @NotNull
        LocalDate dataEntrega) {
}
