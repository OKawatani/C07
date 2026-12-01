# Informações sobre o projeto.

### Tema: Inventário de RPG.
O projeto consiste na modelagem e implementação de um banco de dados para gerenciar o sistema de inventário de um jogo de RPG. O sistema permite armazenar e controlar itens (armas, armaduras, poções, artefatos, etc.), personagens/jogadores, e a relação entre eles — como itens equipados, itens carregados no inventário, quantidade, peso, raridade e atributos especiais. O objetivo é representar de forma estruturada as regras de um jogo de RPG, permitindo consultas como: quais itens um personagem possui, qual a capacidade de carga disponível, quais itens estão à venda em uma loja, entre outras funcionalidades comuns a esse tipo de sistema.

### Integrantes: 

- Eduardo Kawatani Rios - 668 - GES
- Dalmo Ney Vieira Neto - 670 - GES 

### Vídeo de apresentação

[link do YouTube]

https://www.youtube.com/watch?v=US75BraO-JE

## Entregas

| Entrega | Onde está | Conteúdo |
|---|---|---|
| 1. Modelagem | [`Model do RPG.mwb`](Model%20do%20RPG.mwb) | Modelo EER do banco no MySQL Workbench: 9 tabelas e relacionamentos 1:1, 1:N e N:M |
| 2. Implementação do banco | [`Segunda entrega do Projeto`](Segunda%20entrega%20do%20Projeto) | Script SQL final ([`Entrega 2 C07.sql`](Segunda%20entrega%20do%20Projeto/Entrega%202%20C07.sql)) com tabelas, dados, UPDATE/DELETE, ROLE, JOINs, function, view, procedure, trigger e testes |
| 3. Integração com Java | [`Entrega final C07`](Entrega%20final%20C07) | Aplicação Java (Maven + JDBC) com menu CRUD para todas as tabelas e consultas com JOIN |

A pasta [`Atividade de Reposição 19-11`](Atividade%20de%20Reposi%C3%A7%C3%A3o%2019-11) traz o exercício de integração da aula (floricultura), usado como base para a entrega 3.

---

## Como executar

1. No MySQL Workbench, execute o script [`Entrega 2 C07.sql`](Segunda%20entrega%20do%20Projeto/Entrega%202%20C07.sql). Ele cria o banco `inventario_rpg` do zero.
2. Abra a pasta `Entrega final C07/inventario-rpg-java` como projeto Maven no IntelliJ.
3. Confira a senha do MySQL em `src/main/java/br/inatel/c07/dao/ConnectionDAO.java` (padrão: usuário `root`, senha `Root`).
4. Execute a classe `Main`.

Os detalhes de cada entrega estão no README da respectiva pasta.
