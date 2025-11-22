package br.com.fiap.beans;

import java.util.Date;

public class RecomendacaoIa {

    private int idRecomendacao;
    private int idUsuario;
    private int idCurso;
    private String motivo;
    private Date dataRecomendacao;

    public RecomendacaoIa() {}

    public RecomendacaoIa(int idRecomendacao, int idUsuario, int idCurso, String motivo, Date dataRecomendacao) {
        this.idRecomendacao = idRecomendacao;
        this.idUsuario = idUsuario;
        this.idCurso = idCurso;
        this.motivo = motivo;
        this.dataRecomendacao = dataRecomendacao;
    }

    public int getIdRecomendacao() {
        return idRecomendacao;
    }

    public void setIdRecomendacao(int idRecomendacao) {
        this.idRecomendacao = idRecomendacao;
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

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Date getDataRecomendacao() {
        return dataRecomendacao;
    }

    public void setDataRecomendacao(Date dataRecomendacao) {
        this.dataRecomendacao = dataRecomendacao;
    }


}
