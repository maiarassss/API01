package org.example.eventos.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record EventoRequestDTO(

        //TODO: colocar validações de entrada de dados
        @NotBlank(message = "Preencha o nome do evento.")
        String nome,
        String descricao,
        LocalDate dataEvento,
        @Positive(message = "O valor deve ser maior que R$0,00.")
        Double valorIngresso,
        @NotNull(message = "Preencha o ID do local.")
        Long localId
) {
}
