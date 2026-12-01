package br.inatel.c07.model;

public class Classe {
    private int id;
    private String nome;
    private String descricao;
    private int vidaBase;

    public Classe(int id, String nome, String descricao, int vidaBase) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.vidaBase = vidaBase;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public int getVidaBase() { return vidaBase; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " (" + descricao + ") - vida base: " + vidaBase;
    }
}
