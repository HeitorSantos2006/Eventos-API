package com.example.eventos.controller;

import com.example.eventos.model.Evento;
import com.example.eventos.model.Participante;
import com.example.eventos.service.EventoService;
import com.example.eventos.service.ParticipanteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
@Tag(name = "Eventos", description = "Gerenciamento de eventos")
public class EventoController {

    private final EventoService eventoService;
    private final ParticipanteService participanteService;

    @Operation(summary = "Lista todos os eventos cadastrados")
    @GetMapping
    public ResponseEntity<List<Evento>> listarTodos() {
        return ResponseEntity.ok(eventoService.listarTodos());
    }

    @Operation(summary = "Busca um evento pelo id")
    @GetMapping("/{id}")
    public ResponseEntity<Evento> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(eventoService.buscarPorId(id));
    }

    @Operation(summary = "Cadastra um novo evento em um local existente")
    @PostMapping
    public ResponseEntity<Evento> criar(@Valid @RequestBody Evento evento) {
        Evento salvo = eventoService.salvar(evento);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @Operation(summary = "Atualiza um evento existente")
    @PutMapping("/{id}")
    public ResponseEntity<Evento> atualizar(@PathVariable Long id, @Valid @RequestBody Evento evento) {
        return ResponseEntity.ok(eventoService.atualizar(id, evento));
    }

    @Operation(summary = "Remove um evento (e seus participantes, por composição)")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        eventoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Lista os participantes de um evento específico")
    @GetMapping("/{id}/participantes")
    public ResponseEntity<List<Participante>> listarParticipantes(@PathVariable Long id) {
        return ResponseEntity.ok(participanteService.listarPorEvento(id));
    }
}
