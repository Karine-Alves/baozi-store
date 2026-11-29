# Baozi Store

Atividade prática de Desenvolvimento Web Back End do curso de Análise e Desenvolvimento de Sistemas.

**Aluna:** Karine Fernanda Alves Barroso  
**RU:** 5154662

A API registra clientes, produtos e pedidos de uma pequena loja de pão chinês. Cada pedido liga um cliente a um produto e informa a quantidade comprada.

## Tecnologias

Java 21, Spring Boot 3.5.7, Spring Data JPA e banco H2 em arquivo. As entradas e saídas usam JSON.

## Como executar

Instale o JDK 21. O Maven Wrapper baixa a versão do Maven configurada no projeto na primeira execução.

No Windows:

```powershell
./mvnw.cmd test
./mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```sh
chmod +x mvnw
./mvnw test
./mvnw spring-boot:run
```

A aplicação atende em `http://localhost:8080` e escuta apenas no computador local. O banco padrão fica em `data/baozi`.

## Entidades e rotas

| Entidade | Campos | Rota |
| --- | --- | --- |
| Cliente | id, nome, clienteDesde | /api/clientes |
| Produto | id, nome, preco, estoque | /api/produtos |
| Pedido | id, clienteId, produtoId, quantidade | /api/pedidos |

Cada rota aceita POST para criar e GET para listar. Acrescentando `/{id}`, GET consulta um registro e DELETE exclui. Os cadastros retornam 201, as consultas retornam 200 e as exclusões retornam 204, sem corpo.

## Dados do exemplo

Cliente:

```json
{"nome":"Karine Fernanda Alves Barroso5154662","clienteDesde":"2026-11-29"}
```

Produto:

```json
{"nome":"Baozi de carne suína","preco":8.50,"estoque":true}
```

Pedido, usando os IDs devolvidos pelos cadastros:

```json
{"clienteId":1,"produtoId":1,"quantidade":3}
```

O campo estoque informa a disponibilidade do produto. Não há controle numérico de estoque ou campo de total no pedido. Para excluir um cliente ou produto com pedido vinculado, primeiro é preciso excluir o pedido. Caso contrário, a API retorna 409. Registros inexistentes retornam 404 e entradas inválidas retornam 400.

## Testes e capturas

A coleção `postman/BaoziStore.postman_collection.json` contém 14 requisições. Execute na ordem indicada: cadastros, consultas, tentativa de exclusão com vínculo, exclusões e consulta do pedido removido. Ela guarda os IDs retornados em variáveis e confere os status.

Os testes foram executados na interface do Postman em 29/11/2026. As 14 capturas originais estão em `docs/capturas-postman`. O banco de teste começou vazio; os três cadastros receberam ID 1. Os testes de integração estão em `src/test`.

## Organização

`model` contém as entidades JPA; `repository`, o acesso ao banco; `service`, as regras de negócio; `controller`, as rotas HTTP e os erros; e `dto`, os dados de entrada e saída de pedidos.

O diagrama de casos de uso está em `docs/diagrama-casos-de-uso.png`, com a versão editável PlantUML ao lado.

## Banco de dados local

O console está em `http://localhost:8080/h2-console`. Use a URL JDBC `jdbc:h2:file:./data/baozi`, usuário `sa` e senha didática `senha123`, conforme a configuração da atividade.
