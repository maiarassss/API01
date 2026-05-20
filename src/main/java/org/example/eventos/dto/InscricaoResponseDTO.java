package org.example.eventos.dto;

public record InscricaoResponseDTO(
        Long idInscricao,

        String nomeParticipante,

        String emailParticipante,

        String status,

        Long idEvento

) {
}
