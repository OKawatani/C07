package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ClasseDAO extends ConnectionDAO {

    private Classe mapear(ResultSet rs) throws SQLException {
        return new Classe(rs.getInt("id_classe"), rs.getString("nome"), rs.getString("descricao"), rs.getInt("vida_base"));
    }

    public boolean inserir(Classe c) {
        String sql = "INSERT INTO Classe (nome, descricao, vida_base) VALUES (?, ?, ?)";
        return executar(sql, c.getNome(), c.getDescricao(), c.getVidaBase()) > 0;
    }

    public List<Classe> listar() {
        return consultar("SELECT * FROM Classe ORDER BY id_classe", this::mapear);
    }

    public List<Classe> buscarPorNome(String nome) {
        return consultar("SELECT * FROM Classe WHERE nome LIKE ? ORDER BY id_classe", this::mapear, "%" + nome + "%");
    }

    public boolean atualizar(Classe c) {
        String sql = "UPDATE Classe SET nome = ?, descricao = ?, vida_base = ? WHERE id_classe = ?";
        return executar(sql, c.getNome(), c.getDescricao(), c.getVidaBase(), c.getId()) > 0;
    }

    public boolean remover(int id) {
        return executar("DELETE FROM Classe WHERE id_classe = ?", id) > 0;
    }
}
