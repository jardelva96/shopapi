package com.jardelvieira.shopapi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuração global de CORS (Cross-Origin Resource Sharing).
 *
 * Sem isso, o navegador BLOQUEIA chamadas do React (porta 5173)
 * para a API Spring (porta 8080) — política de segurança "same-origin".
 *
 * Aqui liberamos explicitamente:
 *  - origens permitidas (em prod, troque por URL real do front)
 *  - todos os métodos HTTP que a API usa
 *  - todos os headers
 *
 * É uma alternativa global ao @CrossOrigin que colocamos em cada Controller.
 * Os dois funcionam — escolha o que preferir.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:5173", "http://localhost:3000")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .maxAge(3600);
    }
}
