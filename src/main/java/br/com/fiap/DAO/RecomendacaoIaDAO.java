package br.com.fiap.DAO;

import br.com.fiap.beans.RecomendacaoIa;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RecomendacaoIaDAO {

    Connection minhaConexao;

    public RecomendacaoIaDAO() throws SQLException, ClassNotFoundException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    public void inserir(RecomendacaoIa r) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "INSERT INTO RECOMENDACAO_IA (id_usuario, id_curso, motivo, data_recomendacao) VALUES (?, ?, ?, ?)"
        );
        stmt.setInt(1, r.getIdUsuario());
        stmt.setInt(2, r.getIdCurso());
        stmt.setString(3, r.getMotivo());
        stmt.setDate(4, new java.sql.Date(r.getDataRecomendacao().getTime()));
        stmt.execute();
        stmt.close();
    }

    public ArrayList<RecomendacaoIa> selecionar() throws SQLException {
        ArrayList<RecomendacaoIa> lista = new ArrayList<>();
        PreparedStatement stmt = minhaConexao.prepareStatement("SELECT * FROM RECOMENDACAO_IA");
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            RecomendacaoIa r = new RecomendacaoIa(
                    rs.getInt("id_recomendacao"),
                    rs.getInt("id_usuario"),
                    rs.getInt("id_curso"),
                    rs.getString("motivo"),
                    rs.getDate("data_recomendacao")
            );
            lista.add(r);
        }

        rs.close();
        stmt.close();
        return lista;
    }

    public void atualizar(RecomendacaoIa r) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "UPDATE RECOMENDACAO_IA SET id_usuario=?, id_curso=?, motivo=?, data_recomendacao=? WHERE id_recomendacao=?"
        );
        stmt.setInt(1, r.getIdUsuario());
        stmt.setInt(2, r.getIdCurso());
        stmt.setString(3, r.getMotivo());
        stmt.setDate(4, new java.sql.Date(r.getDataRecomendacao().getTime()));
        stmt.setInt(5, r.getIdRecomendacao());
        stmt.execute();
        stmt.close();
    }

    public void deletar(int id) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement("DELETE FROM RECOMENDACAO_IA WHERE id_recomendacao=?");
        stmt.setInt(1, id);
        stmt.execute();
        stmt.close();
    }

}
