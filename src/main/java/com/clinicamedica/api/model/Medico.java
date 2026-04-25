package com.clinicamedica.api.model; // Confirme se o seu pacote está com esse nome

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String crm;
    private String telefone;

    // A MÁGICA DA CHAVE ESTRANGEIRA COMEÇA AQUI:
    @ManyToOne
    @JoinColumn(name = "especialidade_id")
    private Especialidade especialidade;

}
