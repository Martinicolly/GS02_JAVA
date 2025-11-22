package br.com.fiap.DAO;

import br.com.fiap.beans.Mentor;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MentorDAO {

    Connection minhaConexao;

    public MentorDAO() throws ClassNotFoundException, SQLException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    // INSERT
    public void inserir(Mentor mentor) throws SQLException {
        String sql = "INSERT INTO MENTOR (nome, especialidade, experiencia_anos) VALUES (?, ?, ?)";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);

        stmt.setString(1, mentor.getNome());
        stmt.setString(2, mentor.getEspecialidade());
        stmt.setInt(3, mentor.getExperienciaAnos());

        stmt.execute();
        stmt.close();
    }

    // SELECT
    public ArrayList<Mentor> selecionar() throws SQLException {
        ArrayList<Mentor> lista = new ArrayList<>();

        String sql = "SELECT * FROM MENTOR";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            lista.add(new Mentor(
                    rs.getInt("id_mentor"),
                    rs.getString("nome"),
                    rs.getString("especialidade"),
                    rs.getInt("experiencia_anos")
            ));
        }

        rs.close();
        stmt.close();
        return lista;
    }

    // UPDATE
    public void atualizar(Mentor mentor) throws SQLException {
        String sql = "UPDATE MENTOR SET nome=?, especialidade=?, experiencia_anos=? WHERE id_mentor=?";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);

        stmt.setString(1, mentor.getNome());
        stmt.setString(2, mentor.getEspecialidade());
        stmt.setInt(3, mentor.getExperienciaAnos());
        stmt.setInt(4, mentor.getIdMentor());

        stmt.execute();
        stmt.close();
    }

    // DELETE
    public void deletar(int idMentor) throws SQLException {
        String sql = "DELETE FROM MENTOR WHERE id_mentor=?";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);

        stmt.setInt(1, idMentor);
        stmt.execute();
        stmt.close();
    }
}
