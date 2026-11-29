package br.com.baozi.service;
import br.com.baozi.model.Cliente;
import br.com.baozi.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;
@Service
@Transactional
public class ClienteService {
 private final ClienteRepository repository;
 private final PedidoRepository pedidos;
 public ClienteService(ClienteRepository repository, PedidoRepository pedidos) { this.repository=repository; this.pedidos=pedidos; }
 public Cliente criar(Cliente item) { return repository.save(item); }
 @Transactional(readOnly=true)
 public List<Cliente> listar() { return repository.findAll(); }
 @Transactional(readOnly=true)
 public Cliente buscar(Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND,"Cliente não encontrado")); }
 public void excluir(Long id) {
  Cliente item=buscar(id);
  if(pedidos.existsByClienteId(id)) throw new ResponseStatusException(CONFLICT,"Existe pedido vinculado a este cliente");
  repository.delete(item);
 }
}
