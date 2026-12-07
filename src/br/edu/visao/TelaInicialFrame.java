package br.edu.visao;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.SwingWorker;
import javax.swing.UIManager;
import br.edu.conexao.InicializadorBanco;
import br.edu.controle.AgendaController;
import br.edu.visao.componentes.BotaoRetro;
import br.edu.visao.componentes.CampoTextoRetro;
import br.edu.visao.componentes.CartaoRetroPanel;
import br.edu.visao.componentes.FundoFaixasVerdesPanel;
import br.edu.visao.componentes.PaletaProsa;
import br.edu.visao.componentes.TituloProsaLabel;

public class TelaInicialFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private enum EstadoSetup { PRONTO, PRECISA_CRIAR_BANCO, PRECISA_CRIAR_TABELA }

    private final AgendaController controller;
    private final InicializadorBanco inicializador;
    private final CampoTextoRetro campoOperador = new CampoTextoRetro(24);
    private final JLabel statusBanco = new JLabel("Verificando banco de dados...");
    private final BotaoRetro botaoAcessar = new BotaoRetro("ACESSAR AGENDA →", PaletaProsa.OLIVA);
    private final BotaoRetro botaoSair = new BotaoRetro("SAIR", PaletaProsa.CARTAO);
    private final BotaoRetro botaoAtualizarStatus = new BotaoRetro("ATUALIZAR STATUS", PaletaProsa.CARTAO);

    public TelaInicialFrame(AgendaController controller, InicializadorBanco inicializador) {
        super("Prosa Code | Agenda de Contatos v7.1.0");
        this.controller = controller;
        this.inicializador = inicializador;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 650));
        setSize(1024, 720);
        setLocationRelativeTo(null);
        setContentPane(criarConteudo());
        botaoAcessar.addActionListener(e -> iniciarPreparacao(false, false));
        botaoSair.addActionListener(e -> dispose());
        botaoAtualizarStatus.addActionListener(e -> atualizarStatus());
        atualizarStatus();
    }

    private JPanel criarConteudo() {
        FundoFaixasVerdesPanel fundo = new FundoFaixasVerdesPanel();
        fundo.setLayout(new BorderLayout(18, 10));
        fundo.setBorder(BorderFactory.createEmptyBorder(20, 28, 28, 28));

        JPanel topo = new JPanel(new BorderLayout());
        topo.setOpaque(false);
        topo.add(new TituloProsaLabel(), BorderLayout.CENTER);
        fundo.add(topo, BorderLayout.NORTH);

        CartaoRetroPanel cartao = new CartaoRetroPanel();
        cartao.setLayout(new BorderLayout(12, 14));
        cartao.setPreferredSize(new java.awt.Dimension(660, 475));

        JLabel titulo = new JLabel("AGENDA DE CONTATOS v7.1.0", SwingConstants.CENTER);
        titulo.setFont(new Font("Monospaced", Font.BOLD, 22));
        titulo.setForeground(PaletaProsa.VERDE_TEXTO);
        JLabel subtitulo = new JLabel("Seus contatos organizados em um só lugar.", SwingConstants.CENTER);
        subtitulo.setFont(PaletaProsa.FONTE);
        JPanel textos = new JPanel(new BorderLayout(4, 4));
        textos.setOpaque(false);
        textos.add(titulo, BorderLayout.CENTER);
        textos.add(subtitulo, BorderLayout.SOUTH);
        cartao.add(textos, BorderLayout.NORTH);

        JTabbedPane abas = new JTabbedPane();
        abas.setFont(PaletaProsa.FONTE);
        abas.addTab("ENTRAR", criarAbaEntrada());
        abas.addTab("BANCO / STATUS", criarAbaStatus());
        cartao.add(abas, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 3));
        acoes.setOpaque(false);
        botaoAcessar.setPreferredSize(new java.awt.Dimension(260, 50));
        botaoSair.setPreferredSize(new java.awt.Dimension(130, 50));
        acoes.add(botaoAcessar);
        acoes.add(botaoSair);
        cartao.add(acoes, BorderLayout.SOUTH);

        JPanel central = new JPanel(new GridBagLayout());
        central.setOpaque(false);
        central.add(cartao, new GridBagConstraints());
        fundo.add(central, BorderLayout.CENTER);
        return fundo;
    }

    private JPanel criarAbaEntrada() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(6, 12, 8, 12);
        JLabel rotulo = new JLabel("Identificação do operador (opcional)");
        rotulo.setFont(PaletaProsa.FONTE);
        painel.add(rotulo, c);
        c.gridy++;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        painel.add(campoOperador, c);
        c.gridy++;
        c.weighty = 1;
        painel.add(Box.createVerticalGlue(), c);
        return painel;
    }

    private JPanel criarAbaStatus() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setOpaque(false);
        JPanel conteudo = new JPanel();
        conteudo.setOpaque(false);
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));
        JLabel titulo = new JLabel("STATUS DA CONEXÃO MYSQL");
        titulo.setFont(PaletaProsa.FONTE);
        statusBanco.setFont(PaletaProsa.FONTE);
        statusBanco.setForeground(PaletaProsa.VERDE_TEXTO);
        statusBanco.setAlignmentX(CENTER_ALIGNMENT);
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        botaoAtualizarStatus.setAlignmentX(CENTER_ALIGNMENT);
        botaoAtualizarStatus.setPreferredSize(new java.awt.Dimension(210, 42));
        conteudo.add(titulo);
        conteudo.add(Box.createVerticalStrut(16));
        conteudo.add(statusBanco);
        conteudo.add(Box.createVerticalStrut(20));
        conteudo.add(botaoAtualizarStatus);
        painel.add(conteudo);
        return painel;
    }

    private void atualizarStatus() {
        statusBanco.setText("Conferindo dbAgenda e tbContato...");
        botaoAtualizarStatus.setEnabled(false);
        new SwingWorker<String, Void>() {
            @Override protected String doInBackground() throws SQLException {
                if (!inicializador.bancoExiste()) return "Banco dbAgenda não encontrado.";
                if (!inicializador.tabelaExiste()) return "Banco disponível; tabela tbContato não encontrada.";
                return "Conectado: dbAgenda / tbContato disponíveis.";
            }
            @Override protected void done() {
                try { statusBanco.setText(get()); }
                catch (Exception e) { statusBanco.setText("Banco indisponível: " + mensagemRaiz(e)); }
                botaoAtualizarStatus.setEnabled(true);
            }
        }.execute();
    }

    private void iniciarPreparacao(boolean autorizarBanco, boolean autorizarTabela) {
        botaoAcessar.setEnabled(false);
        botaoSair.setEnabled(false);
        botaoAcessar.setText("CONECTANDO...");
        new SwingWorker<EstadoSetup, Void>() {
            @Override protected EstadoSetup doInBackground() throws SQLException {
                if (!inicializador.bancoExiste()) {
                    if (!autorizarBanco) return EstadoSetup.PRECISA_CRIAR_BANCO;
                    if (!inicializador.prepararBanco(true)) throw new SQLException("Não foi possível criar o banco dbAgenda.");
                }
                if (!inicializador.tabelaExiste()) {
                    if (!autorizarTabela) return EstadoSetup.PRECISA_CRIAR_TABELA;
                    if (!inicializador.prepararTabela(true)) throw new SQLException("Não foi possível criar a tabela tbContato.");
                } else if (!inicializador.prepararTabela(true)) {
                    throw new SQLException("Não foi possível migrar a tabela tbContato.");
                }
                return EstadoSetup.PRONTO;
            }

            @Override protected void done() {
                try {
                    EstadoSetup estado = get();
                    if (estado == EstadoSetup.PRECISA_CRIAR_BANCO) {
                        int resposta = confirmar("O banco dbAgenda não existe. Deseja criá-lo agora?");
                        if (resposta == JOptionPane.YES_OPTION) iniciarPreparacao(true, autorizarTabela);
                        else reativarAcoes();
                    } else if (estado == EstadoSetup.PRECISA_CRIAR_TABELA) {
                        int resposta = confirmar("A tabela tbContato não existe. Deseja criá-la agora?");
                        if (resposta == JOptionPane.YES_OPTION) iniciarPreparacao(true, true);
                        else reativarAcoes();
                    } else {
                        String operador = campoOperador.getText().trim();
                        AgendaFrame agenda = new AgendaFrame(controller, operador);
                        agenda.setVisible(true);
                        dispose();
                    }
                } catch (Exception e) {
                    mostrarErro("Não foi possível preparar o acesso ao banco.\n" + mensagemRaiz(e));
                    reativarAcoes();
                }
            }
        }.execute();
    }

    private int confirmar(String texto) {
        return JOptionPane.showConfirmDialog(this, texto, "Preparar banco de dados",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
    }

    private void reativarAcoes() {
        botaoAcessar.setText("ACESSAR AGENDA →");
        botaoAcessar.setEnabled(true);
        botaoSair.setEnabled(true);
        atualizarStatus();
    }

    private String mensagemRaiz(Exception erro) {
        Throwable causa = erro;
        while (causa.getCause() != null) causa = causa.getCause();
        return causa.getMessage() == null ? causa.getClass().getSimpleName() : causa.getMessage();
    }

    private void mostrarErro(String texto) {
        UIManager.put("OptionPane.messageFont", PaletaProsa.FONTE);
        JOptionPane.showMessageDialog(this, texto, "Prosa Code — Aviso", JOptionPane.ERROR_MESSAGE);
    }
}
