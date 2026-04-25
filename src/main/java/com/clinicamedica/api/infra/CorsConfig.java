package com.clinicamedica.api.infra;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // Essa anotação avisa que este arquivo é uma regra de sistema
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // O /** significa "Libere TODAS as URLs da minha API"
                // Abaixo, colocamos as portas padrão onde o React/Vue costumam rodar
                .allowedOrigins("http://localhost:5173", "http://localhost:3000", "http://localhost:5174")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS"); // Libera os comandos de CRUD
    }
}
