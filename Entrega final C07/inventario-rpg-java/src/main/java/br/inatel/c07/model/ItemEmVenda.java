package br.inatel.c07.model;

// Tabela do N:M entre Loja e Item (chave: idLoja + idItem)
public class ItemEmVenda {
    private int idLoja;
    private int idItem;
    private double preco;
    private int quantidadeEstoque;

    public ItemEmVenda(int idLoja, int idItem, double preco, int quantidadeEstoque) {
        this.idLoja = idLoja;
        this.idItem = idItem;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public int getIdLoja() { return idLoja; }
    public int getIdItem() { return idItem; }
    public double getPreco() { return preco; }
    public int getQuantidadeEstoque() { return quantidadeEstoque; }

    @Override
    public String toString() {
        return "loja " + idLoja + " / item " + idItem + " - preço: R$ " + String.format("%.2f", preco)
                + " - estoque: " + quantidadeEstoque;
    }
}
