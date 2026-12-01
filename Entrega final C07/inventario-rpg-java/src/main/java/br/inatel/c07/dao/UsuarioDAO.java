package br.inatel.c07.dao;

import br.inatel.c07.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UsuarioDAO extends ConnectionDAO {

    private Usuario mapear(ResultSet rs) throws SQLException {
        return new Usuario(rs.getInt("id_usuario"), rs.getString("nome_usuario"), rs.getString("email"),
                rs.getString("senha"), rs.getString("data_cadastro"));
    }

    public boolean inserir(Usuario u) {
        String sql = "INSERT INTO Usuario (nome_usuario, email, senha, data_cadastro) VALUES (?, ?, ?, CURDATE())";
        return executar(sql, u.getNomeUsuario(), u.getEmail(), u.getSenha()) > 0;
    }

    public List<Usuario> listar() {
        return consultar("SELECT * FROM Usuario ORDER BY id_usuario", this::mapear);
    }

    public List<Usuario> buscarPorNome(String nome) {
        return consultar("SELECT * FROM Usuario WHERE nome_usuario LIKE ? ORDER BY id_usuario", this::mapear, "%" + nome + "%");
    }

    public boolean atualizar(Usuario u) {
        String sql = "UPDATE Usuario SET nome_usuario = ?, email = ?, senha = ? WHERE id_usuario = ?";
        return executar(sql, u.getNomeUsuario(), u.getEmail(), u.getSenha(), u.getId()) > 0;
    }

    public boolean remover(int id) {
        return executar("DELETE FROM Usuario WHERE id_usuario = ?", id) > 0;
    }
}
