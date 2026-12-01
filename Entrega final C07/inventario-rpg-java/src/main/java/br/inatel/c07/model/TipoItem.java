package br.inatel.c07.model;

public class TipoItem {
    private int id;
    private String nome;
    private boolean permiteEquipar;

    public TipoItem(int id, String nome, boolean permiteEquipar) {
        this.id = id;
        this.nome = nome;
        this.permiteEquipar = permiteEquipar;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public boolean isPermiteEquipar() { return permiteEquipar; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - equipável: " + (permiteEquipar ? "sim" : "não");
    }
}
