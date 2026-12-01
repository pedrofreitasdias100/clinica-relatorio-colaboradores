package com.clinica.colaboradores.controller;
import com.clinica.colaboradores.dto.*;
import com.clinica.colaboradores.service.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping("/api/colaboradores")
public class ColaboradorController {
 private final ColaboradorService service;
 public ColaboradorController(ColaboradorService service){this.service=service;}
 @GetMapping("/catalogos") public java.util.Map<String,Object> catalogos(){return service.catalogos();}
 @GetMapping public List<ColaboradorDTO> listar(@RequestParam(defaultValue="") String nome,@RequestParam(defaultValue="") String cargo){return service.listar(nome,cargo);}
 @GetMapping("/{id}") public ColaboradorDTO buscar(@PathVariable Long id){return service.buscar(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public ColaboradorDTO cadastrar(@Valid @RequestBody ColaboradorRequest r){return service.cadastrar(r);}
 @PutMapping("/{id}") public ColaboradorDTO editar(@PathVariable Long id,@Valid @RequestBody ColaboradorRequest r){return service.editar(id,r);}
 @PatchMapping("/{id}/status") public ColaboradorDTO status(@PathVariable Long id,@RequestParam boolean ativo){return service.status(id,ativo);}
}