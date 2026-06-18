package com.example.eventos.controller;

import com.example.eventos.model.Participante;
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
@RequestMapping("/api/participantes")
@RequiredArgsConstructor
@Tag(name = "Participantes", description = "Gerenciamento de participantes inscritos em eventos")
public class ParticipanteController {

    private final ParticipanteService participanteService;

    @Operation(summary = "Lista todos os participantes cadastrados")
    @GetMapping
    public ResponseEntity<List<Participante>> listarTodos() {
        return ResponseEntity.ok(participanteService.listarTodos());
    }

    @Operation(summary = "Busca um participante pelo id")
    @GetMapping("/{id}")
    public ResponseEntity<Participante> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(participanteService.buscarPorId(id));
    }

    @Operation(summary = "Inscreve um novo participante em um evento existente")
    @PostMapping
    public ResponseEntity<Participante> criar(@Valid @RequestBody Participante participante) {
        Participante salvo = participanteService.salvar(participante);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @Operation(summary = "Atualiza os dados de um participante")
    @PutMapping("/{id}")
    public ResponseEntity<Participante> atualizar(@PathVariable Long id, @Valid @RequestBody Participante participante) {
        return ResponseEntity.ok(participanteService.atualizar(id, participante));
    }

    @Operation(summary = "Remove um participante")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        participanteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
