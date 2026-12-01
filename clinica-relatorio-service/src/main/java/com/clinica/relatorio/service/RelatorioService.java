package com.clinica.relatorio.service;
import com.clinica.relatorio.dto.*;
import com.clinica.relatorio.entity.*;
import com.clinica.relatorio.repository.*;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.*;
import java.util.*;
@Service
public class RelatorioService {
 private final RelatorioRepository repo;
 private final DiscoveryClient discovery;
 private final RestClient client;
 public RelatorioService(RelatorioRepository repo,DiscoveryClient discovery){this.repo=repo;this.discovery=discovery;var factory=new org.springframework.http.client.SimpleClientHttpRequestFactory();factory.setConnectTimeout(5000);factory.setReadTimeout(5000);this.client=RestClient.builder().requestFactory(factory).build();}
 public List<RelatorioDTO> listar(){return repo.findAll().stream().map(RelatorioDTO::de).toList();}
 public RelatorioDTO buscar(Long id){return repo.findById(id).map(RelatorioDTO::de).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 public RelatorioDTO gerar(String tipo,LocalDate inicio,LocalDate fim,String token,String usuario){
 String servico,rota,campo;
 switch(tipo){
 case "pacientes" -> {servico="paciente-service";rota="pacientes";campo="dataCadastro";}
 case "atendimentos" -> {servico="atendimento-service";rota="atendimentos";campo="dataHoraInicio";}
 case "medicamentos" -> {servico="farmacia-service";rota="medicamentos";campo=null;}
 case "colaboradores" -> {servico="colaboradores-service";rota="colaboradores";campo=null;}
 default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Tipo invalido");}
 if((inicio!=null||fim!=null)&&campo==null || inicio!=null&&fim!=null&&inicio.isAfter(fim)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Periodo invalido para este tipo");
 var instancias=discovery.getInstances(servico);
 if(instancias.isEmpty())throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Servico indisponivel");
 JsonNode dados;
 try{dados=client.get().uri(instancias.get(0).getUri().toString()+"/api/"+rota).headers(h->h.setBearerAuth(token)).retrieve().body(JsonNode.class);}catch(org.springframework.web.client.RestClientException e){throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Falha na consulta ao servico");}
 if(dados==null||!dados.isArray())throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Resposta inesperada");
 long total=0;
 for(JsonNode item:dados){if(inicio!=null||fim!=null){String valor=item.path(campo).asText("");LocalDate data;try{data=LocalDate.parse(valor.substring(0,10));}catch(RuntimeException e){throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Data ausente ou invalida");}if(inicio!=null&&data.isBefore(inicio)||fim!=null&&data.isAfter(fim))continue;}total++;}
 Relatorio r=new Relatorio();r.setTipo(tipo);r.setInicio(inicio);r.setFim(fim);r.setTotal(total);r.setGeradoEm(Instant.now());r.setUsuario(usuario);return RelatorioDTO.de(repo.save(r));
 }
}