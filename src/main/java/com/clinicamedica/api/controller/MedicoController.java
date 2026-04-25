package com.clinicamedica.api.controller;

import com.clinicamedica.api.model.Medico;
import com.clinicamedica.api.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    @Autowired
    private MedicoRepository repository;

    // POST: Cadastrar um novo médico
    @PostMapping
    public Medico cadastrar(@RequestBody Medico medico) {
        return repository.save(medico);
    }

    // GET: Listar todos os médicos
    @GetMapping
    public List<Medico> listar() {
        return repository.findAll();
    }

    // --- OS DOIS NOVOS MÉTODOS ---

    // PUT: Atualizar um médico existente
    @PutMapping("/{id}")
    public Medico atualizar(@PathVariable Long id, @RequestBody Medico medicoAtualizado) {
        // 1. O Java procura o médico antigo no banco pelo ID
        Medico medicoAntigo = repository.findById(id).get();

        // 2. Nós atualizamos as informações dele com os dados novos
        medicoAntigo.setNome(medicoAtualizado.getNome());
        medicoAntigo.setCrm(medicoAtualizado.getCrm());
        medicoAntigo.setTelefone(medicoAtualizado.getTelefone());

        // 3. Salvamos por cima
        return repository.save(medicoAntigo);
    }

    // DELETE: Apagar um médico
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}