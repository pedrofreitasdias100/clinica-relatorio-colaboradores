package com.clinica.colaboradores.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record ColaboradorRequest(
 @NotBlank @Size(max=200) String nome,@NotBlank @Size(max=100) String cargo,
 @Size(max=150) String especialidade,@Positive Long usuarioId,
 @NotBlank String cpf,@NotBlank @Email @Size(max=150) String email,
 @NotBlank @Size(max=20) String telefone,@NotBlank @Size(max=100) String horarioTrabalho,
 @NotNull @DecimalMin("0.01") @DecimalMax("168") BigDecimal cargaHorariaSemanal,
 @Positive Long clinicaId,@Positive Long setorId) {}
