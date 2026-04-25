package com.clinicamedica.api.dto;

import com.clinicamedica.api.model.Medico;

public class MedicoDTO {

    // 1. O que nós queremos mostrar na tela?
    private Long id;
    private String nome;
    private String crm;

    // 2. O Tradutor: Pega a entidade completa e extrai só o necessário
    public MedicoDTO(Medico medico) {
        this.id = medico.getId();
        this.nome = medico.getNome();
        this.crm = medico.getCrm();
    }

    // 3. Portas de saída (Getters) para o Spring conseguir ler e transformar em JSON
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getCrm() { return crm; }
}
