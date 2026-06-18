package com.example.eventos.service;

import com.example.eventos.exception.ResourceNotFoundException;
import com.example.eventos.model.Local;
import com.example.eventos.repository.LocalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocalService {

    private final LocalRepository localRepository;

    public List<Local> listarTodos() {
        return localRepository.findAll();
    }

    public Local buscarPorId(Long id) {
        return localRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado com id: " + id));
    }

    public Local salvar(Local local) {
        return localRepository.save(local);
    }

    public Local atualizar(Long id, Local localAtualizado) {
        Local local = buscarPorId(id);
        local.setNome(localAtualizado.getNome());
        local.setEndereco(localAtualizado.getEndereco());
        local.setCidade(localAtualizado.getCidade());
        local.setCapacidade(localAtualizado.getCapacidade());
        return localRepository.save(local);
    }

    public void deletar(Long id) {
        Local local = buscarPorId(id);
        localRepository.delete(local);
    }
}
