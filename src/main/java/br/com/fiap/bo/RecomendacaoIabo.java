package br.com.fiap.bo;

import br.com.fiap.DAO.RecomendacaoIaDAO;
import br.com.fiap.beans.RecomendacaoIa;

import java.util.ArrayList;

public class RecomendacaoIabo {

    RecomendacaoIaDAO dao;

    public ArrayList<RecomendacaoIa> selecionarBo() throws Exception {
        dao = new RecomendacaoIaDAO();
        return dao.selecionar();
    }

    public void inserirBo(RecomendacaoIa r) throws Exception {
        dao = new RecomendacaoIaDAO();
        dao.inserir(r);
    }

    public void atualizarBo(RecomendacaoIa r) throws Exception {
        dao = new RecomendacaoIaDAO();
        dao.atualizar(r);
    }

    public void deletarBo(int id) throws Exception {
        dao = new RecomendacaoIaDAO();
        dao.deletar(id);
    }

}
