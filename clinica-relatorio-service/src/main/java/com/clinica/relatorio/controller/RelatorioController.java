package com.clinica.relatorio.controller;
import com.clinica.relatorio.dto.*;
import com.clinica.relatorio.service.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.http.HttpStatus;
import java.time.LocalDate;
import java.util.List;
@RestController @RequestMapping("/api/relatorios")
public class RelatorioController {
 private final RelatorioService service;
 public RelatorioController(RelatorioService service){this.service=service;}
 @GetMapping public List<RelatorioDTO> listar(){return service.listar();}
 @GetMapping("/{id}") public RelatorioDTO buscar(@PathVariable Long id){return service.buscar(id);}
 @PostMapping("/{tipo}") @ResponseStatus(HttpStatus.CREATED) public RelatorioDTO gerar(@PathVariable String tipo,@RequestParam(required=false) LocalDate inicio,@RequestParam(required=false) LocalDate fim,@AuthenticationPrincipal Jwt jwt){return service.gerar(tipo,inicio,fim,jwt.getTokenValue(),jwt.getSubject());}
}