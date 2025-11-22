package br.com.fiap.beans;

public class Aluno {

    private int rm;
    private String nome;
    private int idade;

    // Construtor vazio
    public Aluno() {
    }

    // Construtor com parâmetros
    public Aluno(int rm, String nome, int idade) {
        this.rm = rm;
        this.nome = nome;
        this.idade = idade;
    }

    // Getters e Setters
    public int getRm() {
        return rm;
    }

    public void setRm(int rm) {
        this.rm = rm;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Exibição
    @Override
    public String toString() {
        return "RM: " + rm +
                " | Nome: " + nome +
                " | Idade: " + idade;
    }
}
