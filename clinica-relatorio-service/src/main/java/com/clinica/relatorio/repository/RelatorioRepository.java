package com.clinica.relatorio.repository;
import com.clinica.relatorio.entity.Relatorio;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RelatorioRepository extends JpaRepository<Relatorio,Long>{}