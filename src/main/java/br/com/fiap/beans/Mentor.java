package br.com.fiap.beans;

public class Mentor {

    private int idMentor;
    private String nome;
    private String especialidade;
    private int experienciaAnos;

    public Mentor() {}

    public Mentor(int idMentor, String nome, String especialidade, int experienciaAnos) {
        this.idMentor = idMentor;
        this.nome = nome;
        this.especialidade = especialidade;
        this.experienciaAnos = experienciaAnos;
    }

    public int getIdMentor() {
        return idMentor;
    }

    public void setIdMentor(int idMentor) {
        this.idMentor = idMentor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public int getExperienciaAnos() {
        return experienciaAnos;
    }

    public void setExperienciaAnos(int experienciaAnos) {
        this.experienciaAnos = experienciaAnos;
    }
}
