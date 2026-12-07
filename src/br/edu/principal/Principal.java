package br.edu.principal;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import br.edu.conexao.Conexao;
import br.edu.conexao.InicializadorBanco;
import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDAO;
import br.edu.visao.TelaInicialFrame;

public class Principal {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                Conexao conexao = new Conexao();
                InicializadorBanco inicializador = new InicializadorBanco(conexao);
                ContatoDAO dao = new ContatoDAO(conexao);
                AgendaController controller = new AgendaController(dao);
                new TelaInicialFrame(controller, inicializador).setVisible(true);
            } catch (RuntimeException e) {
                JOptionPane.showMessageDialog(null, "Não foi possível iniciar a Agenda de Contatos.\n"
                        + e.getMessage(), "Prosa Code — Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
