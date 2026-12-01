package com.clinica.colaboradores.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter @Setter @Entity @Table(name="colaborador")
public class Colaborador {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_colaborador") private Long id;
 @Column(name="nome_completo",nullable=false,length=200) private String nome;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="id_funcao") private Funcao funcao;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="id_especialidade") private Especialidade especialidadeProfissional;
 @Column(name="id_usuario",unique=true) private Long usuarioId;
 @Column(name="id_clinica",nullable=false) private Long clinicaId;
 @Column(name="id_setor",nullable=false) private Long setorId;
 @Column(nullable=false,length=14) private String cpf;
 @Column(nullable=false,length=150) private String email;
 @Column(nullable=false,length=20) private String telefone;
 @Column(name="horario_trabalho",nullable=false,length=100) private String horarioTrabalho;
 @Column(name="carga_horaria_semanal",nullable=false,precision=5,scale=2) private BigDecimal cargaHorariaSemanal;
 @Column(name="data_cadastro",nullable=false) private LocalDateTime dataCadastro=LocalDateTime.now();
 @Column(name="data_inativacao") private LocalDateTime dataInativacao;
 @Column(nullable=false,length=20) private String status="ATIVO";
 public String getCargo(){return funcao==null?null:funcao.getNome();}
 public String getEspecialidade(){return especialidadeProfissional==null?null:especialidadeProfissional.getNome();}
 public boolean isAtivo(){return "ATIVO".equals(status);}
 public void setAtivo(boolean ativo){status=ativo?"ATIVO":"INATIVO";dataInativacao=ativo?null:LocalDateTime.now();}
}
