package com.clinica.colaboradores.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;
@Entity @Immutable @Getter @NoArgsConstructor @Table(name="especialidade")
public class Especialidade {
 @Id @Column(name="id_especialidade") private Long id;
 private String nome;
}
