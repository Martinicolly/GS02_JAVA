package br.com.fiap.bo;

import java.sql.SQLException;
import java.util.ArrayList;

import br.com.fiap.beans.Conquista;
import br.com.fiap.DAO.ConquistaDAO;

public class Conquistabo {


    ConquistaDAO conquistaDAO;

    // SELECT
    public ArrayList<Conquista> selecionarBo() throws ClassNotFoundException, SQLException {
        conquistaDAO = new ConquistaDAO();
        return conquistaDAO.selecionar();
    }

    // INSERT
    public void inserirBo(Conquista c) throws ClassNotFoundException, SQLException {
        ConquistaDAO dao = new ConquistaDAO();
        dao.inserir(c);
    }

    // UPDATE
    public void atualizarBo(Conquista c) throws ClassNotFoundException, SQLException {
        ConquistaDAO dao = new ConquistaDAO();
        dao.atualizar(c);
    }

    // DELETE
    public void deletarBo(int id) throws ClassNotFoundException, SQLException {
        ConquistaDAO dao = new ConquistaDAO();
        dao.deletar(id);
    }


}


