package com.clinica.relatorio.config;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class PersistenciaExceptionHandler {
 @ExceptionHandler({org.springframework.dao.DataAccessException.class,org.springframework.transaction.CannotCreateTransactionException.class})
 @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
 public Map<String,String> indisponivel(){return Map.of("mensagem","Banco de dados temporariamente indisponível.");}
}
