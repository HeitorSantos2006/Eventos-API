package com.example.eventos.service;

import com.example.eventos.exception.ResourceNotFoundException;
import com.example.eventos.model.Evento;
import com.example.eventos.model.Participante;
import com.example.eventos.repository.ParticipanteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParticipanteService {

    private final ParticipanteRepository participanteRepository;
    private final EventoService eventoService;

    public List<Participante> listarTodos() {
        return participanteRepository.findAll();
    }

    public Participante buscarPorId(Long id) {
        return participanteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Participante não encontrado com id: " + id));
    }

    public List<Participante> listarPorEvento(Long eventoId) {
        eventoService.buscarPorId(eventoId); // valida se o evento existe
        return participanteRepository.findByEventoId(eventoId);
    }

    public Participante salvar(Participante participante) {
        Evento evento = eventoService.buscarPorId(participante.getEvento().getId());
        participante.setEvento(evento);
        return participanteRepository.save(participante);
    }

    public Participante atualizar(Long id, Participante participanteAtualizado) {
        Participante participante = buscarPorId(id);
        Evento evento = eventoService.buscarPorId(participanteAtualizado.getEvento().getId());

        participante.setNome(participanteAtualizado.getNome());
        participante.setEmail(participanteAtualizado.getEmail());
        participante.setTelefone(participanteAtualizado.getTelefone());
        participante.setEvento(evento);

        return participanteRepository.save(participante);
    }

    public void deletar(Long id) {
        Participante participante = buscarPorId(id);
        participanteRepository.delete(participante);
    }
}
