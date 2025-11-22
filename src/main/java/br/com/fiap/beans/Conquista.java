package br.com.fiap.beans;

import java.util.Date;

public class Conquista {

    private int idConquista;
    private int idUsuario;
    private String titulo;
    private int pontos;
    private Date dataConquista;

    public Conquista() {}

    public Conquista(int idConquista, int idUsuario, String titulo, int pontos, Date dataConquista) {
        this.idConquista = idConquista;
        this.idUsuario = idUsuario;
        this.titulo = titulo;
        this.pontos = pontos;
        this.dataConquista = dataConquista;
    }

    public int getIdConquista() {
        return idConquista;
    }

    public void setIdConquista(int idConquista) {
        this.idConquista = idConquista;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPontos() {
        return pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    public Date getDataConquista() {
        return dataConquista;
    }

    public void setDataConquista(Date dataConquista) {
        this.dataConquista = dataConquista;
    }

}
