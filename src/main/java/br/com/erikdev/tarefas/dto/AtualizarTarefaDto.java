package br.com.erikdev.tarefas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AtualizarTarefaDto(
        @NotBlank
        String titulo,
        @NotBlank
        String descricao,
        @NotNull
        LocalDate dataEntrega) {
}
