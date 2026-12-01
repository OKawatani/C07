package br.inatel.c07.model;

public class Raca {
    private int id;
    private String nome;
    private int bonusForca;
    private int bonusDestreza;

    public Raca(int id, String nome, int bonusForca, int bonusDestreza) {
        this.id = id;
        this.nome = nome;
        this.bonusForca = bonusForca;
        this.bonusDestreza = bonusDestreza;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getBonusForca() { return bonusForca; }
    public int getBonusDestreza() { return bonusDestreza; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - força: " + bonusForca + " - destreza: " + bonusDestreza;
    }
}
