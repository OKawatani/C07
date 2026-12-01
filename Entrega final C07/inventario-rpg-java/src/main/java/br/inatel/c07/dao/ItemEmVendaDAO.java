package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemEmVendaDAO extends ConnectionDAO {

    private ItemEmVenda mapear(ResultSet rs) throws SQLException {
        return new ItemEmVenda(rs.getInt("id_loja"), rs.getInt("id_item"), rs.getDouble("preco"),
                rs.getInt("quantidade_estoque"));
    }

    public boolean inserir(ItemEmVenda iv) {
        String sql = "INSERT INTO ItemEmVenda (id_loja, id_item, preco, quantidade_estoque) VALUES (?, ?, ?, ?)";
        return executar(sql, iv.getIdLoja(), iv.getIdItem(), iv.getPreco(), iv.getQuantidadeEstoque()) > 0;
    }

    public List<ItemEmVenda> listar() {
        return consultar("SELECT * FROM ItemEmVenda ORDER BY id_loja, id_item", this::mapear);
    }

    public List<ItemEmVenda> buscarPorLoja(int idLoja) {
        return consultar("SELECT * FROM ItemEmVenda WHERE id_loja = ? ORDER BY id_item", this::mapear, idLoja);
    }

    public boolean atualizar(ItemEmVenda iv) {
        String sql = "UPDATE ItemEmVenda SET preco = ?, quantidade_estoque = ? WHERE id_loja = ? AND id_item = ?";
        return executar(sql, iv.getPreco(), iv.getQuantidadeEstoque(), iv.getIdLoja(), iv.getIdItem()) > 0;
    }

    public boolean remover(int idLoja, int idItem) {
        return executar("DELETE FROM ItemEmVenda WHERE id_loja = ? AND id_item = ?", idLoja, idItem) > 0;
    }
}
