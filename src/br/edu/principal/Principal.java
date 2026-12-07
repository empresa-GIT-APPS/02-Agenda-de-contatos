package br.edu.principal;

import java.sql.SQLException;
import java.util.Scanner;

import br.edu.conexao.Conexao;
import br.edu.conexao.InicializadorBanco;
import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDAO;
import br.edu.visao.AgendaView;

public class Principal {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            AgendaView view = new AgendaView(sc);
            Conexao conexao = new Conexao();
            InicializadorBanco inicializador = new InicializadorBanco(conexao);

            try {
                if (!inicializador.bancoExiste()) {
                    if (!view.confirmarCriacaoBanco()) {
                        view.mostrarMensagem("Inicialização cancelada: o banco não foi criado.");
                        return;
                    }
                    if (!inicializador.prepararBanco(true)) {
                        view.mostrarMensagem("Não foi possível preparar o banco de dados.");
                        return;
                    }
                }

                if (!inicializador.tabelaExiste()) {
                    if (!view.confirmarCriacaoTabela()) {
                        view.mostrarMensagem("Inicialização cancelada: a tabela não foi criada.");
                        return;
                    }
                    if (!inicializador.prepararTabela(true)) {
                        view.mostrarMensagem("Não foi possível preparar a tabela de contatos.");
                        return;
                    }
                }

                ContatoDAO dao = new ContatoDAO(conexao);
                AgendaController controller = new AgendaController(dao);
                view.setController(controller);
                view.iniciar();
            } catch (SQLException e) {
                view.mostrarMensagem("Falha ao iniciar ou acessar o banco: " + e.getMessage());
            }
        }
    }
}
