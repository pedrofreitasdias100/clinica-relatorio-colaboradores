package com.clinica.colaboradores.repository;
import com.clinica.colaboradores.entity.Colaborador;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ColaboradorRepository extends JpaRepository<Colaborador,Long> {
 Optional<Colaborador> findByUsuarioId(Long usuarioId);
 List<Colaborador> findByNomeContainingIgnoreCaseAndFuncaoNomeContainingIgnoreCase(String nome,String cargo);
}
