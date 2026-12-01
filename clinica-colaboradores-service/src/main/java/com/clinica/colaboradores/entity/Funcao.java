package com.clinica.colaboradores.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;
@Entity @Immutable @Getter @NoArgsConstructor @Table(name="funcao")
public class Funcao {
 @Id @Column(name="id_funcao") private Long id;
 private String nome;
}
