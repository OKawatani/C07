package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemDeInventarioDAO extends ConnectionDAO {

    private ItemDeInventario mapear(ResultSet rs) throws SQLException {
        return new ItemDeInventario(rs.getInt("id_personagem"), rs.getInt("id_item"), rs.getInt("quantidade"),
                rs.getBoolean("equipado"), rs.getInt("durabilidade_atual"));
    }

    public boolean inserir(ItemDeInventario ii) {
        String sql = "INSERT INTO ItemDeInventario (id_personagem, id_item, quantidade, equipado, durabilidade_atual) "
                + "VALUES (?, ?, ?, ?, ?)";
        return executar(sql, ii.getIdPersonagem(), ii.getIdItem(), ii.getQuantidade(), ii.isEquipado(),
                ii.getDurabilidadeAtual()) > 0;
    }

    public List<ItemDeInventario> listar() {
        return consultar("SELECT * FROM ItemDeInventario ORDER BY id_personagem, id_item", this::mapear);
    }

    public List<ItemDeInventario> buscarPorPersonagem(int idPersonagem) {
        return consultar("SELECT * FROM ItemDeInventario WHERE id_personagem = ? ORDER BY id_item", this::mapear, idPersonagem);
    }

    // UPDATE com filtro (pela chave composta)
    public boolean atualizar(ItemDeInventario ii) {
        String sql = "UPDATE ItemDeInventario SET quantidade = ?, equipado = ?, durabilidade_atual = ? "
                + "WHERE id_personagem = ? AND id_item = ?";
        return executar(sql, ii.getQuantidade(), ii.isEquipado(), ii.getDurabilidadeAtual(),
                ii.getIdPersonagem(), ii.getIdItem()) > 0;
    }

    // UPDATE sem filtro: repara (durabilidade 100) todos os itens de todos os inventários.
    public int repararTodos() {
        return executar("UPDATE ItemDeInventario SET durabilidade_atual = 100");
    }

    public boolean remover(int idPersonagem, int idItem) {
        return executar("DELETE FROM ItemDeInventario WHERE id_personagem = ? AND id_item = ?", idPersonagem, idItem) > 0;
    }
}
