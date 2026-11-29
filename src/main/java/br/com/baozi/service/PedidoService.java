package br.com.baozi.service;
import br.com.baozi.model.*;
import br.com.baozi.repository.PedidoRepository;
import br.com.baozi.dto.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;
@Service
@Transactional
public class PedidoService {
 private final PedidoRepository repository;
 private final ClienteService clientes;
 private final ProdutoService produtos;
 public PedidoService(PedidoRepository repository, ClienteService clientes, ProdutoService produtos) { this.repository=repository; this.clientes=clientes; this.produtos=produtos; }
 public PedidoResponse criar(PedidoRequest entrada) {
  Cliente cliente=clientes.buscar(entrada.clienteId());
  Produto produto=produtos.buscar(entrada.produtoId());
  if(!Boolean.TRUE.equals(produto.getEstoque())) throw new ResponseStatusException(CONFLICT,"Produto indisponível em estoque");
  Pedido p=new Pedido();p.setCliente(cliente);p.setProduto(produto);p.setQuantidade(entrada.quantidade());
  return PedidoResponse.from(repository.save(p));
 }
 @Transactional(readOnly=true)
 public List<PedidoResponse> listar() { return repository.findAll().stream().map(PedidoResponse::from).toList(); }
 @Transactional(readOnly=true)
 public PedidoResponse buscar(Long id) { return PedidoResponse.from(entidade(id)); }
 private Pedido entidade(Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND,"Pedido não encontrado")); }
 public void excluir(Long id) { repository.delete(entidade(id)); }
}
