package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class TipoItemDAO extends ConnectionDAO {

    private TipoItem mapear(ResultSet rs) throws SQLException {
        return new TipoItem(rs.getInt("id_tipo_item"), rs.getString("nome"), rs.getBoolean("permite_equipar"));
    }

    public boolean inserir(TipoItem t) {
        String sql = "INSERT INTO TipoItem (nome, permite_equipar) VALUES (?, ?)";
        return executar(sql, t.getNome(), t.isPermiteEquipar()) > 0;
    }

    public List<TipoItem> listar() {
        return consultar("SELECT * FROM TipoItem ORDER BY id_tipo_item", this::mapear);
    }

    public List<TipoItem> buscarPorNome(String nome) {
        return consultar("SELECT * FROM TipoItem WHERE nome LIKE ? ORDER BY id_tipo_item", this::mapear, "%" + nome + "%");
    }

    public boolean atualizar(TipoItem t) {
        String sql = "UPDATE TipoItem SET nome = ?, permite_equipar = ? WHERE id_tipo_item = ?";
        return executar(sql, t.getNome(), t.isPermiteEquipar(), t.getId()) > 0;
    }

    public boolean remover(int id) {
        return executar("DELETE FROM TipoItem WHERE id_tipo_item = ?", id) > 0;
    }
}
