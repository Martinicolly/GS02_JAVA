package br.com.fiap.DAO;

import br.com.fiap.beans.Usuario;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UsuarioDAO {

    Connection minhaConexao;

    public UsuarioDAO() throws ClassNotFoundException, SQLException {
        this.minhaConexao= new ConexaoFactory().conexao();
    }

    // INSERT
    public void inserir(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO USUARIO (nome, email, data_cadastro, tipo_usuario) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);
        stmt.setString(1, usuario.getNome());
        stmt.setString(2, usuario.getEmail());
        stmt.setDate(3, new java.sql.Date(usuario.getDataCadastro().getTime()));
        stmt.setString(4, usuario.getTipoUsuario());
        stmt.execute();
        stmt.close();
    }

    // SELECT
    public ArrayList<Usuario> selecionar() throws SQLException {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM USUARIO";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            lista.add(new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getDate("data_cadastro"),
                    rs.getString("tipo_usuario")
            ));
        }

        rs.close();
        stmt.close();
        return lista;
    }

    // UPDATE
    public void atualizar(Usuario usuario) throws SQLException {
        String sql = "UPDATE USUARIO SET nome=?, email=?, data_cadastro=?, tipo_usuario=? WHERE id_usuario=?";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);
        stmt.setString(1, usuario.getNome());
        stmt.setString(2, usuario.getEmail());
        stmt.setDate(3, new java.sql.Date(usuario.getDataCadastro().getTime()));
        stmt.setString(4, usuario.getTipoUsuario());
        stmt.setInt(5, usuario.getIdUsuario());
        stmt.execute();
        stmt.close();
    }

    // DELETE
    public void deletar(int idUsuario) throws SQLException {
        String sql = "DELETE FROM USUARIO WHERE id_usuario=?";
        PreparedStatement stmt = minhaConexao.prepareStatement(sql);
        stmt.setInt(1, idUsuario);
        stmt.execute();
        stmt.close();
    }
}
