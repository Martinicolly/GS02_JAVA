package br.com.fiap.bo;

import br.com.fiap.DAO.ProgressoDAO;
import br.com.fiap.beans.Progresso;

import java.util.ArrayList;

public class Progressobo {

    ProgressoDAO dao;

    public ArrayList<Progresso> selecionarBo() throws Exception {
        dao = new ProgressoDAO();
        return dao.selecionar();
    }

    public void inserirBo(Progresso p) throws Exception {
        dao = new ProgressoDAO();
        dao.inserir(p);
    }

    public void atualizarBo(Progresso p) throws Exception {
        dao = new ProgressoDAO();
        dao.atualizar(p);
    }

    public void deletarBo(int id) throws Exception {
        dao = new ProgressoDAO();
        dao.deletar(id);
    }

}
