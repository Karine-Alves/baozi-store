package br.com.baozi.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name="produtos")
public class Produto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @NotBlank @Size(max=120)
 private String nome;
 @NotNull @DecimalMin("0.01") @Digits(integer=10, fraction=2)
 private BigDecimal preco;
 @NotNull
 private Boolean estoque;
 public Produto() {}
 public Long getId() { return id; }
 public String getNome() { return nome; }
 public void setNome(String nome) { this.nome=nome; }
 public BigDecimal getPreco() { return preco; }
 public void setPreco(BigDecimal preco) { this.preco=preco; }
 public Boolean getEstoque() { return estoque; }
 public void setEstoque(Boolean estoque) { this.estoque=estoque; }
}
