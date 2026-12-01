package com.clinica.colaboradores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ColaboradoresServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ColaboradoresServiceApplication.class, args);
    }
}
