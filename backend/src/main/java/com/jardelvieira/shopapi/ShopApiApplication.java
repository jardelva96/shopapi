package com.jardelvieira.shopapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  ShopApiApplication.java                                         ║
 * ║                                                                  ║
 * ║  PONTO DE ENTRADA da aplicação Spring Boot.                      ║
 * ║                                                                  ║
 * ║  A anotação @SpringBootApplication é, na verdade, três em uma:   ║
 * ║   - @Configuration       → marca a classe como fonte de beans    ║
 * ║   - @EnableAutoConfig    → liga a "mágica" do Spring Boot        ║
 * ║                            (autoconfigura DB, Tomcat, JPA...)    ║
 * ║   - @ComponentScan       → escaneia todos os pacotes abaixo      ║
 * ║                            procurando @Service, @Controller etc. ║
 * ║                                                                  ║
 * ║  Quando você executa "mvn spring-boot:run", o Maven chama        ║
 * ║  o método main() abaixo, que sobe o servidor embutido (Tomcat)   ║
 * ║  na porta 8080.                                                  ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@SpringBootApplication
public class ShopApiApplication {

    /**
     * Método main: é por aqui que o Java inicia QUALQUER aplicação.
     * SpringApplication.run() faz todo o trabalho pesado de subir o servidor.
     */
    public static void main(String[] args) {
        SpringApplication.run(ShopApiApplication.class, args);
    }
}
