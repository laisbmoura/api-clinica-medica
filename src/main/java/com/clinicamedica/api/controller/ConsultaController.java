package com.clinicamedica.api.controller;

import com.clinicamedica.api.dto.ConsultaDTO;
import com.clinicamedica.api.model.Consulta;
import com.clinicamedica.api.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    @Autowired
    private ConsultaRepository repository;

    // Método para agendar a consulta (POST)
    @PostMapping
    public Consulta agendar(@RequestBody Consulta consulta) {
        return repository.save(consulta);
    }

    // Método para ver todas as consultas (GET)
    @GetMapping
    public List<ConsultaDTO> listar() {
        // Pega as consultas pesadas e entrelaçadas do banco
        List<Consulta> consultas = repository.findAll();

        // Converte cada uma para o nosso "ticket" limpo e devolve a lista
        return consultas.stream()
                .map(consulta -> new ConsultaDTO(consulta))
                .toList();
    }
}