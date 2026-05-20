package org.example.eventos.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.eventos.model.Evento;

public record InscricaoRequestDTO(

        @NotBlank(message = "Preencha o nome do participante.")
        String nomeParticipante,

        @NotBlank(message = "O e-mail do participante é obrigatório.")
        @Email
        String emailParticipante,

        String status,

        @NotNull(message = "Preencha o id do evento")
        Long idEvento

) {
}
