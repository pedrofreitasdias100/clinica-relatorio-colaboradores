package com.clinica.colaboradores.config;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class PersistenciaExceptionHandler {
 @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
 @ResponseStatus(HttpStatus.CONFLICT)
 public Map<String,String> conflito(){return Map.of("mensagem","Os dados conflitam com um registro ou regra do banco.");}
 @ExceptionHandler({org.springframework.dao.DataAccessException.class,org.springframework.transaction.CannotCreateTransactionException.class})
 @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
 public Map<String,String> indisponivel(){return Map.of("mensagem","Banco de dados temporariamente indisponível.");}
}
