package com.example.eventos.controller;

import com.example.eventos.model.Local;
import com.example.eventos.service.LocalService;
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
@RequestMapping("/api/locais")
@RequiredArgsConstructor
@Tag(name = "Locais", description = "Gerenciamento dos locais onde os eventos ocorrem")
public class LocalController {

    private final LocalService localService;

    @Operation(summary = "Lista todos os locais cadastrados")
    @GetMapping
    public ResponseEntity<List<Local>> listarTodos() {
        return ResponseEntity.ok(localService.listarTodos());
    }

    @Operation(summary = "Busca um local pelo id")
    @GetMapping("/{id}")
    public ResponseEntity<Local> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(localService.buscarPorId(id));
    }

    @Operation(summary = "Cadastra um novo local")
    @PostMapping
    public ResponseEntity<Local> criar(@Valid @RequestBody Local local) {
        Local salvo = localService.salvar(local);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @Operation(summary = "Atualiza um local existente")
    @PutMapping("/{id}")
    public ResponseEntity<Local> atualizar(@PathVariable Long id, @Valid @RequestBody Local local) {
        return ResponseEntity.ok(localService.atualizar(id, local));
    }

    @Operation(summary = "Remove um local")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        localService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
