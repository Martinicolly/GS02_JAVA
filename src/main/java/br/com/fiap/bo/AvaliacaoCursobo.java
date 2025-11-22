package br.com.fiap.bo;

import br.com.fiap.DAO.AvaliacaoCursoDAO;
import br.com.fiap.beans.AvaliacaoCurso;
import java.util.ArrayList;

public class AvaliacaoCursobo {


    AvaliacaoCursoDAO dao;

    public ArrayList<AvaliacaoCurso> selecionarBo() throws Exception {
        dao = new AvaliacaoCursoDAO();
        return dao.selecionar();
    }

    public void inserirBo(AvaliacaoCurso a) throws Exception {
        dao = new AvaliacaoCursoDAO();
        dao.inserir(a);
    }

    public void atualizarBo(AvaliacaoCurso a) throws Exception {
        dao = new AvaliacaoCursoDAO();
        dao.atualizar(a);
    }

    public void deletarBo(int id) throws Exception {
        dao = new AvaliacaoCursoDAO();
        dao.deletar(id);
    }


}
