package br.com.baozi.controller;
import br.com.baozi.model.Cliente;
import br.com.baozi.service.ClienteService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteService service;
 public ClienteController(ClienteService service) { this.service=service; }
 @PostMapping public ResponseEntity<Cliente> criar(@Valid @RequestBody Cliente item) {
  Cliente salvo=service.criar(item);
  return ResponseEntity.created(URI.create("/api/clientes/"+salvo.getId())).body(salvo);
 }
 @GetMapping public List<Cliente> listar() { return service.listar(); }
 @GetMapping("/{id}") public Cliente buscar(@PathVariable Long id) { return service.buscar(id); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { service.excluir(id); return ResponseEntity.noContent().build(); }
}
