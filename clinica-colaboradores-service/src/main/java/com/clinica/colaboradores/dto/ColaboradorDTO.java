package com.clinica.colaboradores.dto;
import com.clinica.colaboradores.entity.Colaborador;
public record ColaboradorDTO(Long id,String nome,String cargo,String especialidade,Long usuarioId,boolean ativo) {
 public static ColaboradorDTO de(Colaborador c){return new ColaboradorDTO(c.getId(),c.getNome(),c.getCargo(),c.getEspecialidade(),c.getUsuarioId(),c.isAtivo());}
}