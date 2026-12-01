package br.inatel.c07.model;

public class Item {
    private int id;
    private int idTipoItem;
    private String nome;
    private String descricao;
    private double peso;
    private String raridade;
    private double valorBase;

    public Item(int id, int idTipoItem, String nome, String descricao, double peso, String raridade, double valorBase) {
        this.id = id;
        this.idTipoItem = idTipoItem;
        this.nome = nome;
        this.descricao = descricao;
        this.peso = peso;
        this.raridade = raridade;
        this.valorBase = valorBase;
    }

    public int getId() { return id; }
    public int getIdTipoItem() { return idTipoItem; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public double getPeso() { return peso; }
    public String getRaridade() { return raridade; }
    public double getValorBase() { return valorBase; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " (" + raridade + ") - tipo: " + idTipoItem
                + " - peso: " + String.format("%.2f", peso) + " - valor: R$ " + String.format("%.2f", valorBase);
    }
}
