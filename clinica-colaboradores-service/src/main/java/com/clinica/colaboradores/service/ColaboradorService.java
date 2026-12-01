package com.clinica.colaboradores.service;
import com.clinica.colaboradores.entity.*;
import com.clinica.colaboradores.dto.*;
import com.clinica.colaboradores.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.*;
@Service
public class ColaboradorService {
 private final ColaboradorRepository repo;
 public ColaboradorService(ColaboradorRepository repo){this.repo=repo;}
 private Colaborador obter(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 public ColaboradorDTO buscar(Long id){return ColaboradorDTO.de(obter(id));}
 public List<ColaboradorDTO> listar(String nome,String cargo){return repo.findByNomeContainingIgnoreCaseAndCargoContainingIgnoreCase(nome,cargo).stream().map(ColaboradorDTO::de).toList();}
 private ColaboradorDTO salvar(Colaborador c,ColaboradorRequest r){
 if(r.usuarioId()!=null && repo.findByUsuarioId(r.usuarioId()).filter(x->!Objects.equals(x.getId(),c.getId())).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Usuario ja vinculado");
 c.setNome(r.nome().trim());c.setCargo(r.cargo().trim());c.setEspecialidade(r.especialidade());c.setUsuarioId(r.usuarioId());return ColaboradorDTO.de(repo.save(c));}
 @Transactional public ColaboradorDTO cadastrar(ColaboradorRequest r){return salvar(new Colaborador(),r);}
 @Transactional public ColaboradorDTO editar(Long id,ColaboradorRequest r){return salvar(obter(id),r);}
 @Transactional public ColaboradorDTO status(Long id,boolean ativo){Colaborador c=obter(id);c.setAtivo(ativo);return ColaboradorDTO.de(repo.save(c));}
}