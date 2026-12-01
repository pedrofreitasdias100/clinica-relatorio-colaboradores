package com.clinica.colaboradores.repository;
import com.clinica.colaboradores.entity.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ColaboradorRepository extends JpaRepository<Colaborador,Long>{
 List<Colaborador> findByNomeContainingIgnoreCaseAndCargoContainingIgnoreCase(String nome,String cargo);
 Optional<Colaborador> findByUsuarioId(Long usuarioId);
}