package br.com.fiap.DAO;

import br.com.fiap.beans.Conquista;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.*;
import java.util.ArrayList;

public class ConquistaDAO {

    Connection minhaConexao;

    public ConquistaDAO() throws SQLException, ClassNotFoundException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    // INSERT
    public void inserir(Conquista c) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "INSERT INTO CONQUISTA (id_usuario, titulo, pontos, data_conquista) VALUES (?, ?, ?, ?)"
        );
        stmt.setInt(1, c.getIdUsuario());
        stmt.setString(2, c.getTitulo());
        stmt.setInt(3, c.getPontos());
        stmt.setDate(4, new java.sql.Date(c.getDataConquista().getTime()));
        stmt.execute();
        stmt.close();
    }

    // SELECT
    public ArrayList<Conquista> selecionar() throws SQLException {
        ArrayList<Conquista> lista = new ArrayList<>();
        PreparedStatement stmt = minhaConexao.prepareStatement("SELECT * FROM CONQUISTA");
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Conquista c = new Conquista(
                    rs.getInt("id_conquista"),
                    rs.getInt("id_usuario"),
                    rs.getString("titulo"),
                    rs.getInt("pontos"),
                    rs.getDate("data_conquista")
            );
            lista.add(c);
        }

        rs.close();
        stmt.close();
        return lista;
    }

    // UPDATE
    public void atualizar(Conquista conquista) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "UPDATE CONQUISTA SET id_usuario=?, titulo=?, pontos=?, data_conquista=? WHERE id_conquista=?"
        );
        stmt.setInt(1, conquista.getIdUsuario());
        stmt.setString(2, conquista.getTitulo());
        stmt.setInt(3, conquista.getPontos());
        stmt.setDate(4, new Date(conquista.getDataConquista().getTime()));
        stmt.setInt(5, conquista.getIdConquista());
        stmt.execute();
        stmt.close();
    }

    // DELETE
    public void deletar(int id) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement("DELETE FROM CONQUISTA WHERE id_conquista=?");
        stmt.setInt(1, id);
        stmt.execute();
        stmt.close();
    }

}
