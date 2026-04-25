package com.clinicamedica.api.dto;

import com.clinicamedica.api.model.Consulta;
import java.time.LocalDateTime;

public class ConsultaDTO {

    // 1. O que queremos no nosso "ticket" final?
    private Long id;
    private String nomeMedico;
    private String nomePaciente;
    private LocalDateTime dataHora;

    // 2. O Tradutor: A mágica acontece aqui!
    public ConsultaDTO(Consulta consulta) {
        this.id = consulta.getId();
        // Entramos no objeto Medico e pegamos SÓ o nome dele
        this.nomeMedico = consulta.getMedico().getNome();
        // Entramos no objeto Paciente e pegamos SÓ o nome dele
        this.nomePaciente = consulta.getPaciente().getNome();
        this.dataHora = consulta.getDataHora();
    }

    // 3. Portas de saída (Getters)
    public Long getId() { return id; }
    public String getNomeMedico() { return nomeMedico; }
    public String getNomePaciente() { return nomePaciente; }
    public LocalDateTime getDataHora() { return dataHora; }
}
