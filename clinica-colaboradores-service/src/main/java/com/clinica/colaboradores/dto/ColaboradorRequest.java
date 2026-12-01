package com.clinica.colaboradores.dto;
import jakarta.validation.constraints.*;
public record ColaboradorRequest(@NotBlank @Size(max=150) String nome, @NotBlank @Size(max=100) String cargo, @Size(max=150) String especialidade, @Positive Long usuarioId) {}