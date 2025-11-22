package br.com.fiap.beans;

import java.util.Date;

public class Progresso {

    private int idProgresso;
    private int idUsuario;
    private int idCurso;
    private double percentual;
    private Date dataAtualizacao;

    public Progresso() {}

    public Progresso(int idProgresso, int idUsuario, int idCurso, double percentual, Date dataAtualizacao) {
        this.idProgresso = idProgresso;
        this.idUsuario = idUsuario;
        this.idCurso = idCurso;
        this.percentual = percentual;
        this.dataAtualizacao = dataAtualizacao;
    }

    public int getIdProgresso() {
        return idProgresso;
    }

    public void setIdProgresso(int idProgresso) {
        this.idProgresso = idProgresso;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public double getPercentual() {
        return percentual;
    }

    public void setPercentual(double percentual) {
        this.percentual = percentual;
    }

    public Date getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(Date dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }


}
