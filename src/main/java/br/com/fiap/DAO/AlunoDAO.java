package br.com.fiap.DAO;

import br.com.fiap.beans.Aluno;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AlunoDAO {

    Connection minhaConexao;

    // Construtor abre a conexão
    public AlunoDAO() throws SQLException, ClassNotFoundException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    // CREATE - Inserir aluno
    public void inserir(Aluno a) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "INSERT INTO ALUNO (rm, nome, idade) VALUES (?, ?, ?)"
        );
        stmt.setInt(1, a.getRm());
        stmt.setString(2, a.getNome());
        stmt.setInt(3, a.getIdade());
        stmt.execute();
        stmt.close();
    }

    // READ - Selecionar todos os alunos
    public ArrayList<Aluno> selecionar() throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement("SELECT * FROM ALUNO");
        ResultSet rs = stmt.executeQuery();

        ArrayList<Aluno> lista = new ArrayList<>();

        while (rs.next()) {
            Aluno a = new Aluno(
                    rs.getInt("rm"),
                    rs.getString("nome"),
                    rs.getInt("idade")
            );
            lista.add(a);
        }

        rs.close();
        stmt.close();
        return lista;
    }

    // UPDATE - Atualizar aluno
    public void atualizar(Aluno a) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "UPDATE ALUNO SET nome=?, idade=? WHERE rm=?"
        );
        stmt.setString(1, a.getNome());
        stmt.setInt(2, a.getIdade());
        stmt.setInt(3, a.getRm());
        stmt.execute();
        stmt.close();
    }

    // DELETE - Deletar aluno por RM
    public void deletar(int rm) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement("DELETE FROM ALUNO WHERE rm=?");
        stmt.setInt(1, rm);
        stmt.execute();
        stmt.close();
    }
}
