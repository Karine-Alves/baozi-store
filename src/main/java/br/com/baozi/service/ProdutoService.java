package br.com.baozi.service;
import br.com.baozi.model.Produto;
import br.com.baozi.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;
@Service
@Transactional
public class ProdutoService {
 private final ProdutoRepository repository;
 private final PedidoRepository pedidos;
 public ProdutoService(ProdutoRepository repository, PedidoRepository pedidos) { this.repository=repository; this.pedidos=pedidos; }
 public Produto criar(Produto item) { return repository.save(item); }
 @Transactional(readOnly=true)
 public List<Produto> listar() { return repository.findAll(); }
 @Transactional(readOnly=true)
 public Produto buscar(Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND,"Produto não encontrado")); }
 public void excluir(Long id) {
  Produto item=buscar(id);
  if(pedidos.existsByProdutoId(id)) throw new ResponseStatusException(CONFLICT,"Existe pedido vinculado a este produto");
  repository.delete(item);
 }
}
