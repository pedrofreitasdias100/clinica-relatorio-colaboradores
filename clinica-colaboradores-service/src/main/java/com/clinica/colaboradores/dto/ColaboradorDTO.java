package com.clinica.colaboradores.dto;
import com.clinica.colaboradores.entity.Colaborador;
import java.math.BigDecimal;
public record ColaboradorDTO(Long id,String nome,String cargo,String especialidade,Long usuarioId,boolean ativo,
 Long clinicaId,Long setorId,Long especialidadeId,String cpf,String email,String telefone,String horarioTrabalho,BigDecimal cargaHorariaSemanal) {
 public static ColaboradorDTO de(Colaborador c){return new ColaboradorDTO(c.getId(),c.getNome(),c.getCargo(),c.getEspecialidade(),c.getUsuarioId(),c.isAtivo(),
 c.getClinicaId(),c.getSetorId(),c.getEspecialidadeProfissional()==null?null:c.getEspecialidadeProfissional().getId(),c.getCpf(),c.getEmail(),c.getTelefone(),c.getHorarioTrabalho(),c.getCargaHorariaSemanal());}
}
