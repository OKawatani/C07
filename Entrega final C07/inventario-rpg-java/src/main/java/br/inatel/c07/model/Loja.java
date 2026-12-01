package br.inatel.c07.model;

public class Loja {
    private int id;
    private String nome;
    private String localizacao;

    public Loja(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getLocalizacao() { return localizacao; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - " + (localizacao == null ? "local desconhecido" : localizacao);
    }
}
