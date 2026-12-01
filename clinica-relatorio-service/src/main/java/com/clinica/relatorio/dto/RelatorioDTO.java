package com.clinica.relatorio.dto;
import com.clinica.relatorio.entity.Relatorio;
import java.time.*;
public record RelatorioDTO(Long id,String tipo,LocalDate inicio,LocalDate fim,long total,Instant geradoEm,String usuario){
 public static RelatorioDTO de(Relatorio r){return new RelatorioDTO(r.getId(),r.getTipo(),r.getInicio(),r.getFim(),r.getTotal(),r.getGeradoEm(),r.getUsuario());}
}