package com.clinica.colaboradores.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Getter @Setter @Entity
public class Colaborador {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String nome;
 @Column(nullable=false) private String cargo;
 private String especialidade;
 @Column(unique=true) private Long usuarioId;
 private boolean ativo=true;
}
