package org.example.eventos.service;

import org.example.eventos.dto.EventoRequestDTO;
import org.example.eventos.dto.EventoResponseDTO;
import org.example.eventos.dto.InscricaoRequestDTO;
import org.example.eventos.dto.InscricaoResponseDTO;
import org.example.eventos.exception.RecursoNaoEncontradoException;
import org.example.eventos.model.Evento;
import org.example.eventos.model.Inscricao;
import org.example.eventos.model.LocalEvento;
import org.example.eventos.repository.EventoRepository;
import org.example.eventos.repository.InscricaoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;


public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    public List<EventoResponseDTO> listarTodos() {
        return eventoRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public EventoResponseDTO buscarPorId(Long id) {
        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Evento não encontrado"));

        return converterParaResponse(evento);
    }


    public EventoResponseDTO cadastrar(EventoRequestDTO dto) {
        Evento evento = eventoRepository.findById(dto.localId())
                .orElseThrow(()-> new RecursoNaoEncontradoException("Erro ao cadastrar."));



        evento.setNome(dto.nome());
        evento.setDescricao(dto.descricao());
        evento.setDataEvento(dto.dataEvento());
        evento.setValorIngresso(dto.valorIngresso());
        evento.setLocalEvento(new LocalEvento());

        Evento salvo = eventoRepository.save(evento);

        return converterParaResponse(salvo);
    }

    private EventoResponseDTO converterParaResponse(Evento evento) {

        return new EventoResponseDTO(
                evento.getIdEvento(),
                evento.getNome(),
                evento.getDescricao(),
                evento.getDataEvento(),
                evento.getValorIngresso(),
                evento.getLocalEvento().getIdLocal()
        )
    }
}
