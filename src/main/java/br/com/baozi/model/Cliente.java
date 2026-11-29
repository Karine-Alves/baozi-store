package br.com.baozi.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name="clientes")
public class Cliente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @NotBlank @Size(max=120)
 private String nome;
 @NotNull @PastOrPresent
 private LocalDate clienteDesde;
 public Cliente() {}
 public Long getId() { return id; }
 public String getNome() { return nome; }
 public void setNome(String nome) { this.nome=nome; }
 public LocalDate getClienteDesde() { return clienteDesde; }
 public void setClienteDesde(LocalDate clienteDesde) { this.clienteDesde=clienteDesde; }
}
