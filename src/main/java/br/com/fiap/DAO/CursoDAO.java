package br.com.fiap.DAO;

import br.com.fiap.beans.Curso;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CursoDAO {

    Connection minhaConexao;

    public CursoDAO() throws SQLException, ClassNotFoundException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    public void inserir(Curso curso) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "INSERT INTO CURSO (id_trilha, id_mentor, titulo, duracao_horas, categoria) VALUES (?, ?, ?, ?, ?)"
        );
        stmt.setInt(1, curso.getIdTrilha());
        stmt.setInt(2, curso.getIdMentor());
        stmt.setString(3, curso.getTitulo());
        stmt.setInt(4, curso.getDuracaoHoras());
        stmt.setString(5, curso.getCategoria());
        stmt.execute();
        stmt.close();
    }

    public ArrayList<Curso> selecionar() throws SQLException {
        ArrayList<Curso> lista = new ArrayList<>();
        PreparedStatement stmt = minhaConexao.prepareStatement("SELECT * FROM CURSO");
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Curso c = new Curso(
                    rs.getInt("id_curso"),
                    rs.getInt("id_trilha"),
                    rs.getInt("id_mentor"),
                    rs.getString("titulo"),
                    rs.getInt("duracao_horas"),
                    rs.getString("categoria")
            );
            lista.add(c);
        }

        rs.close();
        stmt.close();
        return lista;
    }

    public void atualizar(Curso c) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "UPDATE CURSO SET id_trilha=?, id_mentor=?, titulo=?, duracao_horas=?, categoria=? WHERE id_curso=?"
        );
        stmt.setInt(1, c.getIdTrilha());
        stmt.setInt(2, c.getIdMentor());
        stmt.setString(3, c.getTitulo());
        stmt.setInt(4, c.getDuracaoHoras());
        stmt.setString(5, c.getCategoria());
        stmt.setInt(6, c.getIdCurso());
        stmt.execute();
        stmt.close();
    }

    public void deletar(int id) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement("DELETE FROM CURSO WHERE id_curso=?");
        stmt.setInt(1, id);
        stmt.execute();
        stmt.close();
    }

}

