package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RacaDAO extends ConnectionDAO {

    private Raca mapear(ResultSet rs) throws SQLException {
        return new Raca(rs.getInt("id_raca"), rs.getString("nome"), rs.getInt("bonus_forca"), rs.getInt("bonus_destreza"));
    }

    public boolean inserir(Raca r) {
        String sql = "INSERT INTO Raca (nome, bonus_forca, bonus_destreza) VALUES (?, ?, ?)";
        return executar(sql, r.getNome(), r.getBonusForca(), r.getBonusDestreza()) > 0;
    }

    public List<Raca> listar() {
        return consultar("SELECT * FROM Raca ORDER BY id_raca", this::mapear);
    }

    public List<Raca> buscarPorNome(String nome) {
        return consultar("SELECT * FROM Raca WHERE nome LIKE ? ORDER BY id_raca", this::mapear, "%" + nome + "%");
    }

    public boolean atualizar(Raca r) {
        String sql = "UPDATE Raca SET nome = ?, bonus_forca = ?, bonus_destreza = ? WHERE id_raca = ?";
        return executar(sql, r.getNome(), r.getBonusForca(), r.getBonusDestreza(), r.getId()) > 0;
    }

    public boolean remover(int id) {
        return executar("DELETE FROM Raca WHERE id_raca = ?", id) > 0;
    }
}
