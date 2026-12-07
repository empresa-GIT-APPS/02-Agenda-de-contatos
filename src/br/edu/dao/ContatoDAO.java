package br.edu.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.edu.conexao.Conexao;
import br.edu.modelo.Contato;

public class ContatoDAO {

    private final Conexao conexao;

    public ContatoDAO(Conexao conexao) {
        this.conexao = conexao;
    }

    private Connection obterConexao() throws SQLException {
        return conexao.getConexaoAgenda();
    }

    public boolean adicionar(Contato contato) throws SQLException {
        String sql = "INSERT INTO tbContato (nome, cel, email) VALUES (?, ?, ?)";
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getCelular());
            stmt.setString(3, contato.getEmail());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Contato> listar() throws SQLException {
        String sql = "SELECT id, nome, cel, email FROM tbContato ORDER BY nome, id";
        List<Contato> contatos = new ArrayList<>();
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                contatos.add(mapearContato(rs));
            }
        }
        return contatos;
    }

    public Contato buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, cel, email FROM tbContato WHERE id = ?";
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapearContato(rs) : null;
            }
        }
    }

    public List<Contato> buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT id, nome, cel, email FROM tbContato "
                + "WHERE nome LIKE ? ORDER BY nome, id";
        List<Contato> contatos = new ArrayList<>();
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + nome + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    contatos.add(mapearContato(rs));
                }
            }
        }
        return contatos;
    }

    public boolean atualizar(Contato contato) throws SQLException {
        String sql = "UPDATE tbContato SET nome = ?, cel = ?, email = ? WHERE id = ?";
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getCelular());
            stmt.setString(3, contato.getEmail());
            stmt.setInt(4, contato.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM tbContato WHERE id = ?";
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    private Contato mapearContato(ResultSet rs) throws SQLException {
        return new Contato(rs.getInt("id"), rs.getString("nome"),
                rs.getString("cel"), rs.getString("email"));
    }
}
