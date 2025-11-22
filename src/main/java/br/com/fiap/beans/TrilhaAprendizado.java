package br.com.fiap.beans;

public class TrilhaAprendizado {

    private int idTrilha;
    private String nome;
    private String descricao;
    private int nivelDificuldade;

    public TrilhaAprendizado() {}

    public TrilhaAprendizado(int idTrilha, String nome, String descricao, int nivelDificuldade) {
        this.idTrilha = idTrilha;
        this.nome = nome;
        this.descricao = descricao;
        this.nivelDificuldade = nivelDificuldade;
    }

    public int getIdTrilha() {
        return idTrilha;
    }

    public void setIdTrilha(int idTrilha) {
        this.idTrilha = idTrilha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getNivelDificuldade() {
        return nivelDificuldade;
    }

    public void setNivelDificuldade(int nivelDificuldade) {
        this.nivelDificuldade = nivelDificuldade;
    }
}
