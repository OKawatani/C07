package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemDAO extends ConnectionDAO {

    private Item mapear(ResultSet rs) throws SQLException {
        return new Item(rs.getInt("id_item"), rs.getInt("id_tipo_item"), rs.getString("nome"), rs.getString("descricao"),
                rs.getDouble("peso"), rs.getString("raridade"), rs.getDouble("valor_base"));
    }

    public boolean inserir(Item i) {
        String sql = "INSERT INTO Item (id_tipo_item, nome, descricao, peso, raridade, valor_base) VALUES (?, ?, ?, ?, ?, ?)";
        return executar(sql, i.getIdTipoItem(), i.getNome(), i.getDescricao(), i.getPeso(), i.getRaridade(),
                i.getValorBase()) > 0;
    }

    public List<Item> listar() {
        return consultar("SELECT * FROM Item ORDER BY id_item", this::mapear);
    }

    public List<Item> buscarPorRaridade(String raridade) {
        return consultar("SELECT * FROM Item WHERE raridade = ? ORDER BY id_item", this::mapear, raridade);
    }

    // UPDATE com filtro (pelo id)
    public boolean atualizar(Item i) {
        String sql = "UPDATE Item SET id_tipo_item = ?, nome = ?, descricao = ?, peso = ?, raridade = ?, "
                + "valor_base = ? WHERE id_item = ?";
        return executar(sql, i.getIdTipoItem(), i.getNome(), i.getDescricao(), i.getPeso(), i.getRaridade(),
                i.getValorBase(), i.getId()) > 0;
    }

    // UPDATE sem filtro: reajusta o valor base de TODOS os itens em um percentual.
    public int reajustarTodosValores(double percentual) {
        return executar("UPDATE Item SET valor_base = valor_base * (1 + ? / 100)", percentual);
    }

    public boolean remover(int id) {
        return executar("DELETE FROM Item WHERE id_item = ?", id) > 0;
    }
}
