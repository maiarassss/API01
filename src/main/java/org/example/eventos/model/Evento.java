package org.example.eventos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvento;

    private String nome;

    private String descricao;

    private LocalDate dataEvento;

    private Double valorIngresso;

    @ManyToOne
    @JoinColumn(name = "localId")
    private LocalEvento localEvento;

}


