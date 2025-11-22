package br.com.fiap.bo;

import br.com.fiap.DAO.MentorDAO;
import br.com.fiap.beans.Mentor;

import java.sql.SQLException;
import java.util.ArrayList;

public class Mentorbo{

    // SELECT
    public ArrayList<Mentor> selecionarBo() throws ClassNotFoundException, SQLException {
        MentorDAO dao = new MentorDAO();
        return dao.selecionar();
    }

    // INSERT
    public void inserirBo(Mentor mentor) throws ClassNotFoundException, SQLException {
        MentorDAO dao = new MentorDAO();
        dao.inserir(mentor);
    }

    // UPDATE
    public void atualizarBo(Mentor mentor) throws ClassNotFoundException, SQLException {
        MentorDAO dao = new MentorDAO();
        dao.atualizar(mentor);
    }

    // DELETE
    public void deletarBo(int idMentor) throws ClassNotFoundException, SQLException {
        MentorDAO dao = new MentorDAO();
        dao.deletar(idMentor);
    }
}
