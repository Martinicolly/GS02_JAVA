package br.com.fiap.bo;

import br.com.fiap.DAO.TrilhaAprendizadoDAO;
import br.com.fiap.beans.TrilhaAprendizado;

import java.sql.SQLException;
import java.util.ArrayList;

public class TrilhaAprendizadobo {

    // SELECT
    public ArrayList<TrilhaAprendizado> selecionarBo() throws ClassNotFoundException, SQLException {
        TrilhaAprendizadoDAO dao = new TrilhaAprendizadoDAO();
        return dao.selecionar();
    }

    // INSERT
    public void inserirBo(TrilhaAprendizado trilha) throws ClassNotFoundException, SQLException {
        TrilhaAprendizadoDAO dao = new TrilhaAprendizadoDAO();
        dao.inserir(trilha);
    }

    // UPDATE
    public void atualizarBo(TrilhaAprendizado trilha) throws ClassNotFoundException, SQLException {
        TrilhaAprendizadoDAO dao = new TrilhaAprendizadoDAO();
        dao.atualizar(trilha);
    }

    // DELETE
    public void deletarBo(int idTrilha) throws ClassNotFoundException, SQLException {
        TrilhaAprendizadoDAO dao = new TrilhaAprendizadoDAO();
        dao.deletar(idTrilha);
    }
}
