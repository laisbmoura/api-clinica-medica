package com.clinicamedica.api.controller;

import com.clinicamedica.api.dto.PacienteDTO;
import com.clinicamedica.api.model.Paciente;
import com.clinicamedica.api.repository.PacienteRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")

public class PacienteController {

    @Autowired
    private PacienteRepository repository;

    @PostMapping
    public Paciente cadastrar(@Valid @RequestBody Paciente paciente) {
        return repository.save(paciente);
    }

    @GetMapping
    public List<PacienteDTO> listar() {
        // Pega todos os pacientes pesados do banco
        List<Paciente> pacientes = repository.findAll();

        // Transforma cada um na versão "leve" do DTO e devolve a lista
        return pacientes.stream()
                .map(paciente -> new PacienteDTO(paciente))
                .toList();
    }

    @PutMapping("/{id}")

    public Paciente atualizar(@PathVariable Long id, @RequestBody Paciente pacienteAtualizado) {

        // O Java procura o paciente antigo no banco pelo ID
        Paciente pacienteAntigo = repository.findById(id).get();

        pacienteAntigo.setNome(pacienteAtualizado.getNome());
        pacienteAntigo.setCpf(pacienteAtualizado.getCpf());
        pacienteAntigo.setTelefone(pacienteAtualizado.getTelefone());

        // Salvamos por cima

        return repository.save(pacienteAntigo);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }


}

