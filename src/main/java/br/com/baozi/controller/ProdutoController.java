package br.com.baozi.controller;
import br.com.baozi.model.Produto;
import br.com.baozi.service.ProdutoService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
 private final ProdutoService service;
 public ProdutoController(ProdutoService service) { this.service=service; }
 @PostMapping public ResponseEntity<Produto> criar(@Valid @RequestBody Produto item) {
  Produto salvo=service.criar(item);
  return ResponseEntity.created(URI.create("/api/produtos/"+salvo.getId())).body(salvo);
 }
 @GetMapping public List<Produto> listar() { return service.listar(); }
 @GetMapping("/{id}") public Produto buscar(@PathVariable Long id) { return service.buscar(id); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { service.excluir(id); return ResponseEntity.noContent().build(); }
}
