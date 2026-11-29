package br.com.baozi.controller;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.dao.DataIntegrityViolationException;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(ResponseStatusException.class)
 public ResponseEntity<ProblemDetail> regra(ResponseStatusException e) {
  return ResponseEntity.status(e.getStatusCode()).body(ProblemDetail.forStatusAndDetail(e.getStatusCode(),e.getReason()==null?"Erro na solicitação":e.getReason()));
 }
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<ProblemDetail> validacao(MethodArgumentNotValidException e) {
  ProblemDetail p=ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"Verifique os campos informados");
  Map<String,String> campos=new TreeMap<>();
  e.getBindingResult().getFieldErrors().forEach(x -> campos.put(x.getField(),x.getDefaultMessage()));
  p.setProperty("campos",campos);return ResponseEntity.badRequest().body(p);
 }
 @ExceptionHandler(HttpMessageNotReadableException.class)
 public ResponseEntity<ProblemDetail> json(HttpMessageNotReadableException e) {
  return ResponseEntity.badRequest().body(ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"JSON inválido ou campos desconhecidos"));
 }
 @ExceptionHandler(DataIntegrityViolationException.class)
 public ResponseEntity<ProblemDetail> integridade(DataIntegrityViolationException e) {
  return ResponseEntity.status(HttpStatus.CONFLICT).body(ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,"Operação viola um vínculo ou uma restrição do banco de dados"));
 }
}
