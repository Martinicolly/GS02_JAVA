package br.com.fiap.bo;

import java.sql.SQLException;
import java.util.ArrayList;

import br.com.fiap.beans.Curso;
import br.com.fiap.DAO.CursoDAO;

public class Cursobo {

    CursoDAO dao;

    public ArrayList<Curso> selecionarBo() throws ClassNotFoundException, SQLException {
        dao = new CursoDAO();
        return dao.selecionar();
    }

    public void inserirBo(Curso c) throws ClassNotFoundException, SQLException {
        dao = new CursoDAO();
        dao.inserir(c);
    }

    public void atualizarBo(Curso c) throws ClassNotFoundException, SQLException {
        dao = new CursoDAO();
        dao.atualizar(c);
    }

    public void deletarBo(int id) throws ClassNotFoundException, SQLException {
        dao = new CursoDAO();
        dao.deletar(id);
    }

}
