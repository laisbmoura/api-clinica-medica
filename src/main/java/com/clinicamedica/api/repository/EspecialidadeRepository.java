package com.clinicamedica.api.repository; // O seu pacote pode estar um pouco diferente

import com.clinicamedica.api.model.Especialidade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecialidadeRepository extends JpaRepository<Especialidade, Long> {
}