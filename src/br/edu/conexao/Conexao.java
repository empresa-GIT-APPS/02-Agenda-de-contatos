package br.edu.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexao {

    private static final String URL_PADRAO = "jdbc:mysql://localhost:3306/";
    private static final String USUARIO_PADRAO = "root";
    private static final String SENHA_PADRAO = "";
    private static final String BANCO = "dbAgenda";

    private String lerConfiguracao(String nome, String padrao) {
        String valor = System.getenv(nome);
        return valor == null || valor.isBlank() ? padrao : valor;
    }

    private String getUrlServidor() {
        return lerConfiguracao("DB_URL", URL_PADRAO);
    }

    private String getUrlBanco() {
        String url = getUrlServidor();
        int indiceParametros = url.indexOf('?');
        String endereco = indiceParametros >= 0 ? url.substring(0, indiceParametros) : url;
        String parametros = indiceParametros >= 0 ? url.substring(indiceParametros) : "";

        while (endereco.endsWith("/")) {
            endereco = endereco.substring(0, endereco.length() - 1);
        }

        return endereco + "/" + BANCO + parametros;
    }

    private String getUsuario() {
        return lerConfiguracao("DB_USER", USUARIO_PADRAO);
    }

    private String getSenha() {
        String senha = System.getenv("DB_PASSWORD");
        return senha == null ? SENHA_PADRAO : senha;
    }

    public Connection getConexao() throws SQLException {
        return DriverManager.getConnection(getUrlServidor(), getUsuario(), getSenha());
    }

    public Connection getConexaoAgenda() throws SQLException {
        return DriverManager.getConnection(getUrlBanco(), getUsuario(), getSenha());
    }
}
