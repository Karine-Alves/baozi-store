package br.com.baozi;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:test;DB_CLOSE_DELAY=-1","spring.jpa.hibernate.ddl-auto=create-drop"})
@AutoConfigureMockMvc
@Transactional
class ApiIntegrationTest {
 @Autowired MockMvc mvc;
 @Autowired ObjectMapper mapper;
 private long criar(String recurso,String json) throws Exception {
  String body=mvc.perform(post("/api/"+recurso).contentType(MediaType.APPLICATION_JSON).content(json)).andExpect(status().isCreated()).andExpect(header().exists("Location")).andReturn().getResponse().getContentAsString();
  return mapper.readTree(body).get("id").asLong();
 }
 private long cliente() throws Exception { return criar("clientes","{\"nome\":\"Karine Fernanda Alves Barroso5154662\",\"clienteDesde\":\"2026-11-19\"}"); }
 private long produto(boolean estoque) throws Exception { return criar("produtos","{\"nome\":\"Baozi\",\"preco\":8.50,\"estoque\":"+estoque+"}"); }
 @Test void cicloCompletoComIntegridadeReferencial() throws Exception {
  long c=cliente(),p=produto(true);
  long pedido=criar("pedidos","{\"clienteId\":"+c+",\"produtoId\":"+p+",\"quantidade\":3}");
  for(String recurso:new String[]{"clientes","produtos","pedidos"}) mvc.perform(get("/api/"+recurso)).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
  mvc.perform(get("/api/clientes/"+c)).andExpect(status().isOk()).andExpect(jsonPath("$.nome").value("Karine Fernanda Alves Barroso5154662"));
  mvc.perform(get("/api/produtos/"+p)).andExpect(status().isOk()).andExpect(jsonPath("$.preco").value(8.5));
  mvc.perform(get("/api/pedidos/"+pedido)).andExpect(status().isOk()).andExpect(jsonPath("$.clienteId").value(c)).andExpect(jsonPath("$.produtoId").value(p)).andExpect(jsonPath("$.quantidade").value(3));
  mvc.perform(delete("/api/clientes/"+c)).andExpect(status().isConflict());
  mvc.perform(delete("/api/produtos/"+p)).andExpect(status().isConflict());
  mvc.perform(delete("/api/pedidos/"+pedido)).andExpect(status().isNoContent());
  mvc.perform(delete("/api/clientes/"+c)).andExpect(status().isNoContent());
  mvc.perform(delete("/api/produtos/"+p)).andExpect(status().isNoContent());
  mvc.perform(get("/api/pedidos/"+pedido)).andExpect(status().isNotFound());
 }
 @Test void rejeitaDadosInvalidos() throws Exception {
  mvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON).content("{\"nome\":\"\",\"clienteDesde\":\"2026-11-19\"}")).andExpect(status().isBadRequest());
  mvc.perform(post("/api/produtos").contentType(MediaType.APPLICATION_JSON).content("{\"nome\":\"Baozi\",\"preco\":-1,\"estoque\":true}")).andExpect(status().isBadRequest());
  mvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON).content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":0}")).andExpect(status().isBadRequest());
  mvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON).content("{\"clienteId\":999999,\"produtoId\":999999,\"quantidade\":1}")).andExpect(status().isNotFound());
 }
 @Test void rejeitaProdutoIndisponivel() throws Exception {
  long c=cliente(),p=produto(false);
  mvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON).content("{\"clienteId\":"+c+",\"produtoId\":"+p+",\"quantidade\":1}")).andExpect(status().isConflict());
 }
 @Test void inexistentesRetornam404() throws Exception {
  for(String recurso:new String[]{"clientes","produtos","pedidos"}) {
   mvc.perform(get("/api/"+recurso+"/999999")).andExpect(status().isNotFound());
   mvc.perform(delete("/api/"+recurso+"/999999")).andExpect(status().isNotFound());
  }
 }
}
