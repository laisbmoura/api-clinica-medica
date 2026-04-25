package com.clinicamedica.api.dto;

import com.clinicamedica.api.model.Paciente;

public class PacienteDTO {

    // 1. O que queremos mostrar na tela do Front-end?
    private Long id;
    private String nome;
    private String cpf;

    // 2. O Tradutor (Construtor)
    public PacienteDTO(Paciente paciente) {
        this.id = paciente.getId();
        this.nome = paciente.getNome();
        this.cpf = paciente.getCpf();
    }

    // 3. Portas de saída (Getters)
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
}