package br.com.fiap.beans;

public class Curso {

    private int idCurso;
    private int idTrilha;
    private int idMentor;
    private String titulo;
    private int duracaoHoras;
    private String categoria;

    public Curso() {}

    public Curso(int idCurso, int idTrilha, int idMentor, String titulo, int duracaoHoras, String categoria) {
        this.idCurso = idCurso;
        this.idTrilha = idTrilha;
        this.idMentor = idMentor;
        this.titulo = titulo;
        this.duracaoHoras = duracaoHoras;
        this.categoria = categoria;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public int getIdTrilha() {
        return idTrilha;
    }

    public void setIdTrilha(int idTrilha) {
        this.idTrilha = idTrilha;
    }

    public int getIdMentor() {
        return idMentor;
    }

    public void setIdMentor(int idMentor) {
        this.idMentor = idMentor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracaoHoras() {
        return duracaoHoras;
    }

    public void setDuracaoHoras(int duracaoHoras) {
        this.duracaoHoras = duracaoHoras;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }


}
