package org.example.eventos.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record EventoRequestDTO(

        //TODO: colocar validações de entrada de dados
        @NotBlank(message = "Preencha o nome do evento.")
        String nome,

        String descricao,

        @NotNull(message = "Preencha a data do evento.")
        LocalDate dataEvento,

        @NotNull(message = "Prencha o valor do ingresso.")
        @Positive(message = "O valor deve ser maior que R$0,00.")
        Double valorIngresso,

        @NotNull(message = "Preencha o ID do local.")
        Long localId
) {
}
