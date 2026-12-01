package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class LojaDAO extends ConnectionDAO {

    private Loja mapear(ResultSet rs) throws SQLException {
        return new Loja(rs.getInt("id_loja"), rs.getString("nome"), rs.getString("localizacao"));
    }

    public boolean inserir(Loja l) {
        return executar("INSERT INTO Loja (nome, localizacao) VALUES (?, ?)", l.getNome(), l.getLocalizacao()) > 0;
    }

    public List<Loja> listar() {
        return consultar("SELECT * FROM Loja ORDER BY id_loja", this::mapear);
    }

    public List<Loja> buscarPorNome(String nome) {
        return consultar("SELECT * FROM Loja WHERE nome LIKE ? ORDER BY id_loja", this::mapear, "%" + nome + "%");
    }

    public boolean atualizar(Loja l) {
        String sql = "UPDATE Loja SET nome = ?, localizacao = ? WHERE id_loja = ?";
        return executar(sql, l.getNome(), l.getLocalizacao(), l.getId()) > 0;
    }

    public boolean remover(int id) {
        return executar("DELETE FROM Loja WHERE id_loja = ?", id) > 0;
    }
}
