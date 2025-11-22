package br.com.fiap.DAO;

import br.com.fiap.beans.AvaliacaoCurso;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AvaliacaoCursoDAO {

    Connection minhaConexao;

    public AvaliacaoCursoDAO() throws SQLException, ClassNotFoundException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    public void inserir(AvaliacaoCurso a) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "INSERT INTO AVALIACAO_CURSO (id_usuario, id_curso, nota, comentario, data_avaliacao) VALUES (?, ?, ?, ?, ?)"
        );
        stmt.setInt(1, a.getIdUsuario());
        stmt.setInt(2, a.getIdCurso());
        stmt.setInt(3, a.getNota());
        stmt.setString(4, a.getComentario());
        stmt.setDate(5, new java.sql.Date(a.getDataAvaliacao().getTime()));
        stmt.execute();
        stmt.close();
    }

    public ArrayList<AvaliacaoCurso> selecionar() throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement("SELECT * FROM AVALIACAO_CURSO");
        ResultSet rs = stmt.executeQuery();

        ArrayList<AvaliacaoCurso> lista = new ArrayList<>();

        while (rs.next()) {
            AvaliacaoCurso a = new AvaliacaoCurso(
                    rs.getInt("id_avaliacao"),
                    rs.getInt("id_usuario"),
                    rs.getInt("id_curso"),
                    rs.getInt("nota"),
                    rs.getString("comentario"),
                    rs.getDate("data_avaliacao")
            );
            lista.add(a);
        }

        rs.close();
        stmt.close();
        return lista;
    }

    public void atualizar(AvaliacaoCurso a) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "UPDATE AVALIACAO_CURSO SET id_usuario=?, id_curso=?, nota=?, comentario=?, data_avaliacao=? WHERE id_avaliacao=?"
        );
        stmt.setInt(1, a.getIdUsuario());
        stmt.setInt(2, a.getIdCurso());
        stmt.setInt(3, a.getNota());
        stmt.setString(4, a.getComentario());
        stmt.setDate(5, new java.sql.Date(a.getDataAvaliacao().getTime()));
        stmt.setInt(6, a.getIdAvaliacao());
        stmt.execute();
        stmt.close();
    }

    public void deletar(int id) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement("DELETE FROM AVALIACAO_CURSO WHERE id_avaliacao=?");
        stmt.setInt(1, id);
        stmt.execute();
        stmt.close();
    }

}
