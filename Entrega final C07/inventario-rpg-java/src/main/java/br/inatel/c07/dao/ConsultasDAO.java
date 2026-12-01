package br.inatel.c07.dao;

import java.util.List;

// Consultas com JOIN: uma para cada tipo de relacionamento (1:1, 1:N e N:M).
public class ConsultasDAO extends ConnectionDAO {

    // 1:1 - cada Usuario tem um Personagem
    public List<String> usuariosEPersonagens() {
        String sql = "SELECT u.nome_usuario, p.nome AS personagem, p.nivel "
                + "FROM Usuario u INNER JOIN Personagem p ON p.id_usuario = u.id_usuario";
        return consultar(sql, rs -> rs.getString("nome_usuario") + " -> " + rs.getString("personagem")
                + " (nível " + rs.getInt("nivel") + ")");
    }

    // 1:N - uma Classe/Raça tem vários Personagens
    public List<String> personagensComClasseERaca() {
        String sql = "SELECT p.nome AS personagem, c.nome AS classe, r.nome AS raca "
                + "FROM Personagem p "
                + "INNER JOIN Classe c ON c.id_classe = p.id_classe "
                + "INNER JOIN Raca r ON r.id_raca = p.id_raca";
        return consultar(sql, rs -> rs.getString("personagem") + " - " + rs.getString("classe")
                + " - " + rs.getString("raca"));
    }

    // N:M - Personagem x Item (tabela ItemDeInventario)
    public List<String> inventarioDosPersonagens() {
        String sql = "SELECT p.nome AS personagem, i.nome AS item, ii.quantidade, ii.equipado "
                + "FROM Personagem p "
                + "INNER JOIN ItemDeInventario ii ON ii.id_personagem = p.id_personagem "
                + "INNER JOIN Item i ON i.id_item = ii.id_item";
        return consultar(sql, rs -> rs.getString("personagem") + " carrega " + rs.getInt("quantidade") + "x "
                + rs.getString("item") + (rs.getBoolean("equipado") ? " (equipado)" : ""));
    }

    // N:M - Loja x Item (tabela ItemEmVenda)
    public List<String> itensAVendaNasLojas() {
        String sql = "SELECT l.nome AS loja, i.nome AS item, iv.preco, iv.quantidade_estoque "
                + "FROM Loja l "
                + "INNER JOIN ItemEmVenda iv ON iv.id_loja = l.id_loja "
                + "INNER JOIN Item i ON i.id_item = iv.id_item";
        return consultar(sql, rs -> rs.getString("loja") + " vende " + rs.getString("item") + " por R$ "
                + String.format("%.2f", rs.getDouble("preco")) + " (estoque: " + rs.getInt("quantidade_estoque") + ")");
    }
}
