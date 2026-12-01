package br.inatel.c07.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Classe base de todos os DAOs: abre a conexão, executa os comandos com parâmetros (?)
// e fecha os recursos no finally.
public abstract class ConnectionDAO {

    Connection connection;        // Conexão com o banco
    PreparedStatement pst;        // Comando SQL com parâmetros (?)
    ResultSet rs;                 // Resultado das consultas (SELECT)

    // Dados de acesso: ajuste para o seu MySQL.
    String host = env("DB_HOST", "localhost");
    String port = env("DB_PORT", "3306");
    String database = env("DB_NAME", "inventario_rpg");
    String user = env("DB_USER", "root");
    String password = env("DB_PASSWORD", "Root");
    String url = "jdbc:mysql://" + host + ":" + port + "/" + database;

    // Converte uma linha do ResultSet em um objeto (cada DAO diz como).
    public interface Mapeador<T> {
        T mapear(ResultSet rs) throws SQLException;
    }

    // Abre a conexão com o banco
    public Connection connectToDb() {
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco de dados: " + e.getMessage());
        }
        return connection;
    }

    // INSERT, UPDATE e DELETE: devolve o número de linhas afetadas (-1 se der erro).
    protected int executar(String sql, Object... parametros) {
        if (connectToDb() == null) return -1;
        try {
            pst = connection.prepareStatement(sql);
            preencherParametros(parametros);
            return pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
            return -1;
        } finally {
            fecharRecursos();
        }
    }

    // SELECT: percorre o ResultSet com rs.next() e monta a lista de objetos.
    protected <T> List<T> consultar(String sql, Mapeador<T> mapeador, Object... parametros) {
        List<T> lista = new ArrayList<>();
        if (connectToDb() == null) return lista;
        try {
            pst = connection.prepareStatement(sql);
            preencherParametros(parametros);
            rs = pst.executeQuery();
            while (rs.next()) {
                lista.add(mapeador.mapear(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    private void preencherParametros(Object... parametros) throws SQLException {
        for (int i = 0; i < parametros.length; i++) {
            pst.setObject(i + 1, parametros[i]);
        }
    }

    // Libera os recursos na ordem inversa da abertura.
    protected void fecharRecursos() {
        try {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.out.println("Erro ao fechar recursos: " + e.getMessage());
        }
        rs = null;
        pst = null;
        connection = null;
    }

    private static String env(String nome, String padrao) {
        String valor = System.getenv(nome);
        return valor != null ? valor : padrao;
    }
}
