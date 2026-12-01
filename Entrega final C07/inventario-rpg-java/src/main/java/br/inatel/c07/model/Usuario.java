package br.inatel.c07.model;

public class Usuario {
    private int id;
    private String nomeUsuario;
    private String email;
    private String senha;
    private String dataCadastro;

    public Usuario(int id, String nomeUsuario, String email, String senha, String dataCadastro) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.email = email;
        this.senha = senha;
        this.dataCadastro = dataCadastro;
    }

    public int getId() { return id; }
    public String getNomeUsuario() { return nomeUsuario; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }
    public String getDataCadastro() { return dataCadastro; }

    @Override
    public String toString() {
        return "[" + id + "] " + nomeUsuario + " - " + email + " - cadastro: " + dataCadastro;
    }
}
