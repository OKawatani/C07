package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PersonagemDAO extends ConnectionDAO {

    private Personagem mapear(ResultSet rs) throws SQLException {
        return new Personagem(rs.getInt("id_personagem"), rs.getInt("id_usuario"), rs.getInt("id_classe"),
                rs.getInt("id_raca"), rs.getObject("id_mentor", Integer.class), rs.getString("nome"),
                rs.getInt("nivel"), rs.getInt("experiencia"), rs.getInt("vida_atual"),
                rs.getDouble("capacidade_carga"), rs.getString("data_criacao"));
    }

    public boolean inserir(Personagem p) {
        String sql = "INSERT INTO Personagem (id_usuario, id_classe, id_raca, id_mentor, nome, nivel, "
                + "vida_atual, capacidade_carga, data_criacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?, NOW())";
        return executar(sql, p.getIdUsuario(), p.getIdClasse(), p.getIdRaca(), p.getIdMentor(), p.getNome(),
                p.getNivel(), p.getVidaAtual(), p.getCapacidadeCarga()) > 0;
    }

    public List<Personagem> listar() {
        return consultar("SELECT * FROM Personagem ORDER BY id_personagem", this::mapear);
    }

    public List<Personagem> buscarPorNome(String nome) {
        return consultar("SELECT * FROM Personagem WHERE nome LIKE ? ORDER BY id_personagem", this::mapear, "%" + nome + "%");
    }

    public boolean atualizar(Personagem p) {
        String sql = "UPDATE Personagem SET nome = ?, nivel = ?, experiencia = ?, vida_atual = ?, "
                + "capacidade_carga = ? WHERE id_personagem = ?";
        return executar(sql, p.getNome(), p.getNivel(), p.getExperiencia(), p.getVidaAtual(),
                p.getCapacidadeCarga(), p.getId()) > 0;
    }

    public boolean remover(int id) {
        return executar("DELETE FROM Personagem WHERE id_personagem = ?", id) > 0;
    }
}
