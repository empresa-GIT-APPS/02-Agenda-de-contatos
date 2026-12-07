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

    private static final String COLUNAS = "id, nome, cel, email, categoria, favorito, endereco, observacoes";

    private final Conexao conexao;

    public ContatoDAO(Conexao conexao) {
        this.conexao = conexao;
    }

    private Connection obterConexao() throws SQLException {
        return conexao.getConexaoAgenda();
    }

    public boolean adicionar(Contato contato) throws SQLException {
        String sql = "INSERT INTO tbContato (nome, cel, email, categoria, favorito, endereco, observacoes) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getCelular());
            stmt.setString(3, contato.getEmail());
            stmt.setString(4, contato.getCategoria());
            stmt.setBoolean(5, contato.isFavorito());
            stmt.setString(6, contato.getEndereco());
            stmt.setString(7, contato.getObservacoes());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Contato> listar() throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM tbContato ORDER BY nome, id";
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
        String sql = "SELECT " + COLUNAS + " FROM tbContato WHERE id = ?";
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapearContato(rs) : null;
            }
        }
    }

    public List<Contato> buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM tbContato "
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
        String sql = "UPDATE tbContato SET nome = ?, cel = ?, email = ?, categoria = ?, "
                + "favorito = ?, endereco = ?, observacoes = ? WHERE id = ?";
        try (Connection conn = obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getCelular());
            stmt.setString(3, contato.getEmail());
            stmt.setString(4, contato.getCategoria());
            stmt.setBoolean(5, contato.isFavorito());
            stmt.setString(6, contato.getEndereco());
            stmt.setString(7, contato.getObservacoes());
            stmt.setInt(8, contato.getId());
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

    public int excluirVarios(List<Integer> ids) throws SQLException {
        if (ids == null || ids.isEmpty()) return 0;
        String sql = "DELETE FROM tbContato WHERE id = ?";
        try (Connection conn = obterConexao()) {
            boolean autoCommitOriginal = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                int excluidos = 0;
                for (int id : ids) {
                    stmt.setInt(1, id);
                    if (stmt.executeUpdate() != 1) {
                        throw new SQLException("O contato de ID " + id + " não foi encontrado; exclusão em lote cancelada.");
                    }
                    excluidos++;
                }
                conn.commit();
                return excluidos;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(autoCommitOriginal);
            }
        }
    }

    public List<Contato> listarFavoritos() throws SQLException {
        return listarPorConsulta("SELECT " + COLUNAS + " FROM tbContato WHERE favorito = ? ORDER BY nome, id", true);
    }

    public List<Contato> listarPorCategoria(String categoria) throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM tbContato WHERE categoria = ? ORDER BY nome, id";
        List<Contato> contatos = new ArrayList<>();
        try (Connection conn = obterConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, categoria);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) contatos.add(mapearContato(rs));
            }
        }
        return contatos;
    }

    public boolean alternarFavorito(int id, boolean favorito) throws SQLException {
        String sql = "UPDATE tbContato SET favorito = ? WHERE id = ?";
        try (Connection conn = obterConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, favorito);
            stmt.setInt(2, id);
            return stmt.executeUpdate() > 0;
        }
    }

    private List<Contato> listarPorConsulta(String sql, boolean favorito) throws SQLException {
        List<Contato> contatos = new ArrayList<>();
        try (Connection conn = obterConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, favorito);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) contatos.add(mapearContato(rs));
            }
        }
        return contatos;
    }

    private Contato mapearContato(ResultSet rs) throws SQLException {
        return new Contato(rs.getInt("id"), rs.getString("nome"), rs.getString("cel"),
                rs.getString("email"), rs.getString("categoria"), rs.getBoolean("favorito"),
                rs.getString("endereco"), rs.getString("observacoes"));
    }
}
