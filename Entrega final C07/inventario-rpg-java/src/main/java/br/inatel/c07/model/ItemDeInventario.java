package br.inatel.c07.model;

// Tabela do N:M entre Personagem e Item (chave: idPersonagem + idItem)
public class ItemDeInventario {
    private int idPersonagem;
    private int idItem;
    private int quantidade;
    private boolean equipado;
    private int durabilidadeAtual;

    public ItemDeInventario(int idPersonagem, int idItem, int quantidade, boolean equipado, int durabilidadeAtual) {
        this.idPersonagem = idPersonagem;
        this.idItem = idItem;
        this.quantidade = quantidade;
        this.equipado = equipado;
        this.durabilidadeAtual = durabilidadeAtual;
    }

    public int getIdPersonagem() { return idPersonagem; }
    public int getIdItem() { return idItem; }
    public int getQuantidade() { return quantidade; }
    public boolean isEquipado() { return equipado; }
    public int getDurabilidadeAtual() { return durabilidadeAtual; }

    @Override
    public String toString() {
        return "personagem " + idPersonagem + " / item " + idItem + " - qtd: " + quantidade
                + " - equipado: " + (equipado ? "sim" : "não") + " - durabilidade: " + durabilidadeAtual;
    }
}
