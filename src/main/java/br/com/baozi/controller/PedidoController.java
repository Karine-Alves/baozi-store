package br.com.baozi.controller;
import br.com.baozi.dto.*;
import br.com.baozi.service.PedidoService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
 private final PedidoService service;
 public PedidoController(PedidoService service) { this.service=service; }
 @PostMapping public ResponseEntity<PedidoResponse> criar(@Valid @RequestBody PedidoRequest entrada) {
  PedidoResponse salvo=service.criar(entrada);
  return ResponseEntity.created(URI.create("/api/pedidos/"+salvo.id())).body(salvo);
 }
 @GetMapping public List<PedidoResponse> listar() { return service.listar(); }
 @GetMapping("/{id}") public PedidoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { service.excluir(id); return ResponseEntity.noContent().build(); }
}
