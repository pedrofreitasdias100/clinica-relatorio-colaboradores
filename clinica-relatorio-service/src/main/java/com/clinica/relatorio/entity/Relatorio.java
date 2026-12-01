package com.clinica.relatorio.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.*;
@Entity @Getter @Setter
public class Relatorio {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String tipo;
 private LocalDate inicio;
 private LocalDate fim;
 private long total;
 private Instant geradoEm;
 private String usuario;
}