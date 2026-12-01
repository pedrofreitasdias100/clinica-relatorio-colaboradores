package com.clinica.colaboradores.service;
import com.clinica.colaboradores.entity.*;
import com.clinica.colaboradores.dto.*;
import com.clinica.colaboradores.repository.*;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.*;
@Service
public class ColaboradorService {
 private final ColaboradorRepository repo; private final JdbcTemplate jdbc; private final EntityManager em;
 public ColaboradorService(ColaboradorRepository repo,JdbcTemplate jdbc,EntityManager em){this.repo=repo;this.jdbc=jdbc;this.em=em;}
 private Colaborador obter(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @Transactional(readOnly=true) public ColaboradorDTO buscar(Long id){return ColaboradorDTO.de(obter(id));}
 @Transactional(readOnly=true) public List<ColaboradorDTO> listar(String nome,String cargo){return repo.findByNomeContainingIgnoreCaseAndFuncaoNomeContainingIgnoreCase(nome,cargo).stream().map(ColaboradorDTO::de).toList();}
 private Long identificador(String sql,Object...params){var ids=jdbc.queryForList(sql,Long.class,params);if(ids.isEmpty())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Referência de cadastro inválida");return ids.getFirst();}
 private ColaboradorDTO salvar(Colaborador c,ColaboradorRequest r){
  if(r.usuarioId()!=null&&repo.findByUsuarioId(r.usuarioId()).filter(x->!Objects.equals(x.getId(),c.getId())).isPresent())throw new ResponseStatusException(HttpStatus.CONFLICT,"Usuário já vinculado");
  Long clinica=r.clinicaId()!=null?r.clinicaId():identificador("select id_clinica from usuario where id_usuario=? and status=true",Long.valueOf(SecurityContextHolder.getContext().getAuthentication().getName()));
  identificador("select id_clinica from clinica where id_clinica=? and status='ATIVO'",clinica);
  Long setor=r.setorId()!=null?r.setorId():identificador("select id_setor from setor where id_clinica=? and status='ATIVO' order by id_setor",clinica);
  identificador("select id_setor from setor where id_setor=? and id_clinica=? and status='ATIVO'",setor,clinica);
  if(r.usuarioId()!=null)identificador("select id_usuario from usuario where id_usuario=? and id_clinica=? and status=true",r.usuarioId(),clinica);
  String cpf=r.cpf().replaceAll("\\D","");if(!cpf.matches("[0-9]{11}"))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"CPF deve conter 11 dígitos");
  Long funcao=identificador("select id_funcao from funcao where upper(nome)=upper(?)",r.cargo().trim());
  c.setFuncao(em.getReference(Funcao.class,funcao));
  c.setEspecialidadeProfissional(r.especialidade()==null||r.especialidade().isBlank()?null:em.getReference(Especialidade.class,identificador("select id_especialidade from especialidade where lower(nome)=lower(?)",r.especialidade().trim())));
  c.setNome(r.nome().trim());c.setUsuarioId(r.usuarioId());c.setClinicaId(clinica);c.setSetorId(setor);c.setCpf(cpf);c.setEmail(r.email().trim().toLowerCase(Locale.ROOT));c.setTelefone(r.telefone());c.setHorarioTrabalho(r.horarioTrabalho());c.setCargaHorariaSemanal(r.cargaHorariaSemanal());
  return ColaboradorDTO.de(repo.saveAndFlush(c));
 }
 @Transactional public ColaboradorDTO cadastrar(ColaboradorRequest r){return salvar(new Colaborador(),r);}
 @Transactional public ColaboradorDTO editar(Long id,ColaboradorRequest r){return salvar(obter(id),r);}
 @Transactional public ColaboradorDTO status(Long id,boolean ativo){Colaborador c=obter(id);c.setAtivo(ativo);return ColaboradorDTO.de(repo.save(c));}
 public Map<String,Object> catalogos(){return Map.of("clinicas",jdbc.queryForList("select id_clinica as id,nome_fantasia as nome from clinica where status='ATIVO'"),"setores",jdbc.queryForList("select id_setor as id,id_clinica as clinica_id,nome from setor where status='ATIVO'"),"funcoes",jdbc.queryForList("select id_funcao as id,nome from funcao"),"especialidades",jdbc.queryForList("select id_especialidade as id,nome from especialidade"));}
}
