package br.com.fiap.DAO;

import br.com.fiap.beans.TrilhaAprendizado;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TrilhaAprendizadoDAO {

    Connection minhaConexao;

    public TrilhaAprendizadoDAO() throws ClassNotFoundException, SQLException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    // INSERT
    public void inserir(TrilhaAprendizado trilha) throws SQLException {
        String sql = "INSERT INTO TRILHA_APRENDIZADO (nome, descricao, nivel_dificuldade) VALUES (?, ?, ?)";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);

        stmt.setString(1, trilha.getNome());
        stmt.setString(2, trilha.getDescricao());
        stmt.setInt(3, trilha.getNivelDificuldade());

        stmt.execute();
        stmt.close();
    }

    // SELECT
    public ArrayList<TrilhaAprendizado> selecionar() throws SQLException {
        ArrayList<TrilhaAprendizado> lista = new ArrayList<>();

        String sql = "SELECT * FROM TRILHA_APRENDIZADO";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            lista.add(new TrilhaAprendizado(
                    rs.getInt("id_trilha"),
                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getInt("nivel_dificuldade")
            ));
        }

        rs.close();
        stmt.close();
        return lista;
    }

    // UPDATE
    public void atualizar(TrilhaAprendizado trilha) throws SQLException {
        String sql = "UPDATE TRILHA_APRENDIZADO SET nome=?, descricao=?, nivel_dificuldade=? WHERE id_trilha=?";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);

        stmt.setString(1, trilha.getNome());
        stmt.setString(2, trilha.getDescricao());
        stmt.setInt(3, trilha.getNivelDificuldade());
        stmt.setInt(4, trilha.getIdTrilha());

        stmt.execute();
        stmt.close();
    }

    // DELETE
    public void deletar(int idTrilha) throws SQLException {
        String sql = "DELETE FROM TRILHA_APRENDIZADO WHERE id_trilha=?";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);

        stmt.setInt(1, idTrilha);
        stmt.execute();
        stmt.close();
    }
}
