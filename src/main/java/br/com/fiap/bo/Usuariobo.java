package br.com.fiap.bo;

import br.com.fiap.DAO.UsuarioDAO;
import br.com.fiap.beans.Usuario;

import java.sql.SQLException;
import java.util.ArrayList;

public class Usuariobo{

    // SELECT
    public ArrayList<Usuario> selecionarBo() throws ClassNotFoundException, SQLException {
        UsuarioDAO dao = new UsuarioDAO();
        return dao.selecionar();
    }

    // INSERT
    public void inserirBo(Usuario usuario) throws ClassNotFoundException, SQLException {
        UsuarioDAO dao = new UsuarioDAO();
        dao.inserir(usuario);
    }

    // UPDATE
    public void atualizarBo(Usuario usuario) throws ClassNotFoundException, SQLException {
        UsuarioDAO dao = new UsuarioDAO();
        dao.atualizar(usuario);
    }

    // DELETE
    public void deletarBo(int idUsuario) throws ClassNotFoundException, SQLException {
        UsuarioDAO dao = new UsuarioDAO();
        dao.deletar(idUsuario);
    }
}
