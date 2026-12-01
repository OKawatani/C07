package br.inatel.c07.model;

public class Personagem {
    private int id;
    private int idUsuario;
    private int idClasse;
    private int idRaca;
    private Integer idMentor;      // pode ser NULL no banco
    private String nome;
    private int nivel;
    private int experiencia;
    private int vidaAtual;
    private double capacidadeCarga;
    private String dataCriacao;

    public Personagem(int id, int idUsuario, int idClasse, int idRaca, Integer idMentor, String nome,
                      int nivel, int experiencia, int vidaAtual, double capacidadeCarga, String dataCriacao) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.idClasse = idClasse;
        this.idRaca = idRaca;
        this.idMentor = idMentor;
        this.nome = nome;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.vidaAtual = vidaAtual;
        this.capacidadeCarga = capacidadeCarga;
        this.dataCriacao = dataCriacao;
    }

    public int getId() { return id; }
    public int getIdUsuario() { return idUsuario; }
    public int getIdClasse() { return idClasse; }
    public int getIdRaca() { return idRaca; }
    public Integer getIdMentor() { return idMentor; }
    public String getNome() { return nome; }
    public int getNivel() { return nivel; }
    public int getExperiencia() { return experiencia; }
    public int getVidaAtual() { return vidaAtual; }
    public double getCapacidadeCarga() { return capacidadeCarga; }
    public String getDataCriacao() { return dataCriacao; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - nível " + nivel + " - XP: " + experiencia + " - vida: " + vidaAtual
                + " - carga: " + String.format("%.2f", capacidadeCarga)
                + " - usuário: " + idUsuario + " - classe: " + idClasse + " - raça: " + idRaca
                + " - mentor: " + (idMentor == null ? "nenhum" : idMentor);
    }
}
