package br.com.fiap.bo;

import br.com.fiap.DAO.AlunoDAO;
import br.com.fiap.beans.Aluno;
import java.util.ArrayList;

public class Alunobo {
    AlunoDAO dao;

    // Selecionar todos os alunos
    public ArrayList<Aluno> selecionarBo() throws Exception {
        dao = new AlunoDAO();
        return dao.selecionar();
    }

    // Inserir aluno
    public void inserirBo(Aluno a) throws Exception {
        dao = new AlunoDAO();
        dao.inserir(a);
    }

    // Atualizar aluno
    public void atualizarBo(Aluno a) throws Exception {
        dao = new AlunoDAO();
        dao.atualizar(a);
    }

    // Deletar aluno por RM
    public void deletarBo(int rm) throws Exception {
        dao = new AlunoDAO();
        dao.deletar(rm);
    }
}
