# Baozi Store

API REST de cadastro de clientes, produtos e pedidos de uma loja de pão chinês. Projeto Java 17 com Spring Boot, Spring Data JPA e H2.

## Executar

1. Instale um JDK 17 ou 21 e Maven 3.9 (ou use o suporte Maven do VS Code). Confira `java -version` e `mvn -version` no terminal.
2. Abra a pasta que contém o `pom.xml` no VS Code. No terminal, execute `mvn spring-boot:run`. Na primeira vez, é necessário acesso à internet para baixar as dependências.
3. A API ficará em `http://localhost:8080`. O banco H2 é criado automaticamente na pasta `data/`.
4. Para rodar o teste automatizado, execute `mvn test` em outro terminal ou após parar a aplicação.

## Postman

Importe `postman/Baozi_Store.postman_collection.json`. Em Variables da coleção, troque `NomeRU` por seu nome seguido do RU, sem alterar o restante do exemplo. Salve e execute as 12 requisições em ordem, individualmente, clicando em Send. Tire os prints de cada resposta: POST (201), GET (200) e DELETE (204). Os IDs são armazenados automaticamente pela coleção. Faça os DELETEs somente após as consultas e comece pelo pedido para respeitar as chaves estrangeiras. Não inclua dados pessoais no repositório público.

O cenário utiliza Baozi tradicional, preço R$ 8,50, estoque disponível e pedido de três unidades. A data do cadastro usada no exemplo é 30/11/2026.

## Endpoints

| Entidade | Criar | Listar | Consultar | Excluir |
|---|---|---|---|---|
| Cliente | POST /clientes | GET /clientes | GET /clientes/{id} | DELETE /clientes/{id} |
| Produto | POST /produtos | GET /produtos | GET /produtos/{id} | DELETE /produtos/{id} |
| Pedido | POST /pedidos | GET /pedidos | GET /pedidos/{id} | DELETE /pedidos/{id} |

Os POSTs recebem JSON. O pedido referencia cliente e produto por ID. A resposta contém `id`, `clienteId`, `produtoId` e `quantidade`. Os relacionamentos são mapeados com `@ManyToOne` e impedem registros sem referências válidas. O campo `estoque` é booleano, indicando disponibilidade, não a quantidade de unidades em estoque.

O código retorna 404 para registros inexistentes, 400 para dados inválidos e 409 para produto indisponível ou tentativa de excluir cliente/produto com pedidos relacionados.

## Organização

- `model`: entidades JPA.
- `repository`: interfaces Spring Data JPA.
- `controller`: rotas REST e validação de entradas.
- `src/main/resources/application.properties`: configuração do banco H2.
- `src/test`: teste de integração do fluxo de cadastro, consulta e exclusão.

## Publicação

Crie um repositório vazio no GitHub e envie os arquivos desta pasta, preservando os diretórios. Não envie `target/` ou `data/`. Copie o endereço real do repositório para o relatório. Se utilizar Git no terminal, substitua a URL pelo endereço do seu repositório:

```sh
git init
git add .
git commit -m "Implementa API REST Baozi Store"
git branch -M main
git remote add origin URL_DO_REPOSITORIO
git push -u origin main
```
