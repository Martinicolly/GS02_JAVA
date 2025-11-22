package br.com.fiap.DAO;

import br.com.fiap.beans.Progresso;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProgressoDAO {


    Connection minhaConexao;

    public ProgressoDAO() throws SQLException, ClassNotFoundException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    public void inserir(Progresso p) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "INSERT INTO PROGRESSO (id_usuario, id_curso, percentual, data_atualizacao) VALUES (?, ?, ?, ?)"
        );
        stmt.setInt(1, p.getIdUsuario());
        stmt.setInt(2, p.getIdCurso());
        stmt.setDouble(3, p.getPercentual());
        stmt.setDate(4, new java.sql.Date(p.getDataAtualizacao().getTime()));
        stmt.execute();
        stmt.close();
    }

    public ArrayList<Progresso> selecionar() throws SQLException {
        ArrayList<Progresso> lista = new ArrayList<>();
        PreparedStatement stmt = minhaConexao.prepareStatement("SELECT * FROM PROGRESSO");
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Progresso p = new Progresso(
                    rs.getInt("id_progresso"),
                    rs.getInt("id_usuario"),
                    rs.getInt("id_curso"),
                    rs.getDouble("percentual"),
                    rs.getDate("data_atualizacao")
            );
            lista.add(p);
        }

        rs.close();
        stmt.close();
        return lista;
    }

    public void atualizar(Progresso p) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "UPDATE PROGRESSO SET id_usuario=?, id_curso=?, percentual=?, data_atualizacao=? WHERE id_progresso=?"
        );
        stmt.setInt(1, p.getIdUsuario());
        stmt.setInt(2, p.getIdCurso());
        stmt.setDouble(3, p.getPercentual());
        stmt.setDate(4, new java.sql.Date(p.getDataAtualizacao().getTime()));
        stmt.setInt(5, p.getIdProgresso());
        stmt.execute();
        stmt.close();
    }

    public void deletar(int id) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement("DELETE FROM PROGRESSO WHERE id_progresso=?");
        stmt.setInt(1, id);
        stmt.execute();
        stmt.close();
    }

}
