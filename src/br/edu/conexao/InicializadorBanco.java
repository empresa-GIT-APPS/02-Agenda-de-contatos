package br.edu.conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class InicializadorBanco {

    private static final String BANCO = "dbAgenda";
    private static final String TABELA = "tbContato";

    private final Conexao conexao;

    public InicializadorBanco(Conexao conexao) {
        this.conexao = conexao;
    }

    public boolean bancoExiste() throws SQLException {
        String sql = "SELECT SCHEMA_NAME FROM INFORMATION_SCHEMA.SCHEMATA WHERE SCHEMA_NAME = ?";
        try (Connection conn = conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, BANCO);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean prepararBanco(boolean autorizarCriacao) throws SQLException {
        if (bancoExiste()) {
            return true;
        }
        if (!autorizarCriacao) {
            return false;
        }

        String sql = "CREATE DATABASE IF NOT EXISTS " + BANCO
                + " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
        try (Connection conn = conexao.getConexao();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        }
        return bancoExiste();
    }

    public boolean tabelaExiste() throws SQLException {
        String sql = "SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES "
                + "WHERE TABLE_SCHEMA = ? AND TABLE_NAME = ? AND TABLE_TYPE = 'BASE TABLE'";
        try (Connection conn = conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, BANCO);
            stmt.setString(2, TABELA);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean prepararTabela(boolean autorizarCriacao) throws SQLException {
        boolean existe = tabelaExiste();
        if (!existe && !autorizarCriacao) {
            return false;
        }

        String sql = "CREATE TABLE IF NOT EXISTS " + BANCO + "." + TABELA + " ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "nome VARCHAR(100) NOT NULL, "
                + "cel VARCHAR(20), "
                + "email VARCHAR(100), "
                + "categoria VARCHAR(40) NOT NULL DEFAULT 'Geral', "
                + "favorito TINYINT(1) NOT NULL DEFAULT 0, "
                + "endereco VARCHAR(150), "
                + "observacoes VARCHAR(255)"
                + ") CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
        try (Connection conn = conexao.getConexao();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        }
        if (!tabelaExiste()) return false;
        migrarColunasExtras();
        return true;
    }

    private void migrarColunasExtras() throws SQLException {
        String[][] colunas = {
            {"categoria", "VARCHAR(40) NOT NULL DEFAULT 'Geral'"},
            {"favorito", "TINYINT(1) NOT NULL DEFAULT 0"},
            {"endereco", "VARCHAR(150) NULL"},
            {"observacoes", "VARCHAR(255) NULL"}
        };
        String consulta = "SELECT 1 FROM INFORMATION_SCHEMA.COLUMNS "
                + "WHERE TABLE_SCHEMA = ? AND TABLE_NAME = ? AND COLUMN_NAME = ?";
        for (String[] coluna : colunas) {
            boolean existe;
            try (Connection conn = conexao.getConexaoAgenda();
                 PreparedStatement stmt = conn.prepareStatement(consulta)) {
                stmt.setString(1, BANCO);
                stmt.setString(2, TABELA);
                stmt.setString(3, coluna[0]);
                try (ResultSet rs = stmt.executeQuery()) { existe = rs.next(); }
            }
            if (!existe) {
                String sql = "ALTER TABLE " + BANCO + "." + TABELA + " ADD COLUMN "
                        + coluna[0] + " " + coluna[1];
                try (Connection conn = conexao.getConexaoAgenda(); Statement stmt = conn.createStatement()) {
                    stmt.executeUpdate(sql);
                }
            }
        }
    }
}
