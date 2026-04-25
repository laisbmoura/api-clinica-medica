package com.clinicamedica.api.controller;

import com.clinicamedica.api.model.Especialidade;
import com.clinicamedica.api.repository.EspecialidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Avisa o Java que essa classe vai responder requisições da internet
@RequestMapping("/api/especialidades") // A URL que vamos digitar no navegador
public class EspecialidadeController {

    @Autowired
    private EspecialidadeRepository repository; // Chama a ponte do banco de dados

    // Método que será chamado quando acessarmos a URL
    @GetMapping
    public List<Especialidade> listar() {
        return repository.findAll(); // Vai no PostgreSQL, busca tudo e devolve!
    }


    @PostMapping

    public Especialidade cadastrar(@RequestBody Especialidade especialidade) {

        // Pega o JSON que vai chegar da internet, tranforma no obejto Especialidade e salva nob banco.

        return repository.save(especialidade);

    }

    //Atualizar existente

    @PutMapping("/{id}")

    public Especialidade atualizar(@PathVariable Long id, @RequestBody Especialidade especialidadeAtualizada) {

        Especialidade especialidadeAntiga = repository.findById(id).get();

        especialidadeAntiga.setNome(especialidadeAtualizada.getNome());

        return repository.save(especialidadeAntiga);

    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {

        repository.deleteById(id);
    }
}
