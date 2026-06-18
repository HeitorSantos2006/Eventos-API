package com.example.eventos.service;

import com.example.eventos.exception.ResourceNotFoundException;
import com.example.eventos.model.Evento;
import com.example.eventos.model.Local;
import com.example.eventos.repository.EventoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository eventoRepository;
    private final LocalService localService;

    public List<Evento> listarTodos() {
        return eventoRepository.findAll();
    }

    public Evento buscarPorId(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado com id: " + id));
    }

    public Evento salvar(Evento evento) {
        Local local = localService.buscarPorId(evento.getLocal().getId());
        evento.setLocal(local);
        return eventoRepository.save(evento);
    }

    public Evento atualizar(Long id, Evento eventoAtualizado) {
        Evento evento = buscarPorId(id);
        Local local = localService.buscarPorId(eventoAtualizado.getLocal().getId());

        evento.setNome(eventoAtualizado.getNome());
        evento.setDataEvento(eventoAtualizado.getDataEvento());
        evento.setDescricao(eventoAtualizado.getDescricao());
        evento.setLocal(local);

        return eventoRepository.save(evento);
    }

    public void deletar(Long id) {
        Evento evento = buscarPorId(id);
        eventoRepository.delete(evento);
    }
}
