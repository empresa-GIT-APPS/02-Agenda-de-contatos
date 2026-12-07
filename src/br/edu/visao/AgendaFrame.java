package br.edu.visao;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import br.edu.controle.AgendaController;
import br.edu.modelo.Contato;
import br.edu.visao.componentes.BotaoRetro;
import br.edu.visao.componentes.CampoTextoRetro;
import br.edu.visao.componentes.CartaoRetroPanel;
import br.edu.visao.componentes.ComboRetro;
import br.edu.visao.componentes.FundoFaixasVerdesPanel;
import br.edu.visao.componentes.PaletaProsa;
import br.edu.visao.componentes.TituloProsaLabel;

public class AgendaFrame extends JFrame {
    private static final long serialVersionUID = 1L;

	private enum Filtro { TODOS, FAVORITOS, CATEGORIA }
    private static final String[] CATEGORIAS = {"Geral", "Família", "Amigos", "Trabalho"};

    private final AgendaController controller;
    private final String operador;
    private final CampoTextoRetro campoId = new CampoTextoRetro(8);
    private final CampoTextoRetro campoNome = new CampoTextoRetro(22);
    private final CampoTextoRetro campoCelular = new CampoTextoRetro(22);
    private final CampoTextoRetro campoEmail = new CampoTextoRetro(22);
    private final ComboRetro campoCategoria = new ComboRetro(CATEGORIAS);
    private final JCheckBox campoFavorito = new JCheckBox("Favorito (★)");
    private final CampoTextoRetro campoEndereco = new CampoTextoRetro(22);
    private final JTextArea campoObservacoes = new JTextArea(3, 22);
    private final CampoTextoRetro campoBusca = new CampoTextoRetro(25);
    private final ComboRetro filtroCategoria = new ComboRetro(CATEGORIAS);
    private final DefaultTableModel modeloTabela = new DefaultTableModel(
            new Object[]{"ID", "★", "Nome", "Celular", "E-mail", "Categoria", "Endereço"}, 0) {
        private static final long serialVersionUID = 1L;
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable tabela = new JTable(modeloTabela);
    private final List<Contato> contatosExibidos = new ArrayList<>();
    private List<Contato> contatos = new ArrayList<>();
    private Filtro filtro = Filtro.TODOS;

    public AgendaFrame(AgendaController controller, String operador) {
        super("Prosa Code | Agenda de Contatos v7.0.0");
        this.controller = controller;
        this.operador = operador == null || operador.isBlank() ? "" : operador.trim();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1120, 760));
        setSize(1360, 850);
        setLocationRelativeTo(null);
        setContentPane(criarConteudo());
        configurarTabela();
        configurarEventos();
        carregarContatos();
    }

    private JPanel criarConteudo() {
        FundoFaixasVerdesPanel fundo = new FundoFaixasVerdesPanel();
        fundo.setLayout(new BorderLayout(16, 14));
        fundo.setBorder(BorderFactory.createEmptyBorder(14, 20, 22, 24));

        JPanel topo = new JPanel(new BorderLayout(8, 0));
        topo.setOpaque(false);
        topo.add(new TituloProsaLabel(), BorderLayout.WEST);
        JLabel tituloAgenda = new JLabel("AGENDA DE CONTATOS  |  v7.0.0", SwingConstants.CENTER);
        tituloAgenda.setFont(new Font("Monospaced", Font.BOLD, 19));
        tituloAgenda.setForeground(Color.WHITE);
        topo.add(tituloAgenda, BorderLayout.SOUTH);
        if (!operador.isBlank()) {
            JLabel labelOperador = new JLabel("OPERADOR: " + operador);
            labelOperador.setFont(PaletaProsa.FONTE);
            labelOperador.setForeground(Color.WHITE);
            topo.add(labelOperador, BorderLayout.EAST);
        }
        fundo.add(topo, BorderLayout.NORTH);

        JPanel conteudo = new JPanel(new BorderLayout(18, 0));
        conteudo.setOpaque(false);
        CartaoRetroPanel formulario = criarCartaoFormulario();
        formulario.setPreferredSize(new java.awt.Dimension(450, 600));
        conteudo.add(formulario, BorderLayout.WEST);
        conteudo.add(criarCartaoLista(), BorderLayout.CENTER);
        fundo.add(conteudo, BorderLayout.CENTER);
        return fundo;
    }

    private CartaoRetroPanel criarCartaoFormulario() {
        CartaoRetroPanel cartao = new CartaoRetroPanel();
        cartao.setLayout(new BorderLayout(8, 10));
        cartao.add(tituloCartao("CADASTRO E EDIÇÃO"), BorderLayout.NORTH);

        campoId.setEditable(false);
        campoId.setBackground(PaletaProsa.CARTAO);
        estilizarAreaObservacoes();
        campoFavorito.setFont(PaletaProsa.FONTE);
        campoFavorito.setForeground(PaletaProsa.PRETO);
        campoFavorito.setOpaque(false);

        JPanel campos = new JPanel(new GridBagLayout());
        campos.setOpaque(false);
        adicionarCampo(campos, "ID", campoId, 0);
        adicionarCampo(campos, "Nome *", campoNome, 1);
        adicionarCampo(campos, "Celular *", campoCelular, 2);
        adicionarCampo(campos, "E-mail", campoEmail, 3);
        adicionarCampo(campos, "Categoria", campoCategoria, 4);
        adicionarCampo(campos, "Favorito", campoFavorito, 5);
        adicionarCampo(campos, "Endereço/Cidade", campoEndereco, 6);
        JScrollPane observacoes = new JScrollPane(campoObservacoes);
        observacoes.setBorder(BorderFactory.createLineBorder(PaletaProsa.PRETO, 2));
        adicionarCampo(campos, "Observações", observacoes, 7);
        cartao.add(campos, BorderLayout.CENTER);

        BotaoRetro salvar = new BotaoRetro("SALVAR CONTATO", PaletaProsa.OLIVA);
        BotaoRetro limpar = new BotaoRetro("LIMPAR CAMPOS", PaletaProsa.CARTAO);
        BotaoRetro excluir = new BotaoRetro("EXCLUIR CONTATO", PaletaProsa.PERIGO);
        salvar.setFont(new Font("Monospaced", Font.BOLD, 12));
        limpar.setFont(new Font("Monospaced", Font.BOLD, 12));
        excluir.setFont(new Font("Monospaced", Font.BOLD, 12));
        JPanel botoes = new JPanel(new java.awt.GridLayout(3, 1, 0, 8));
        botoes.setOpaque(false);
        botoes.add(salvar);
        botoes.add(limpar);
        botoes.add(excluir);
        cartao.add(botoes, BorderLayout.SOUTH);
        salvar.addActionListener(e -> salvarContato());
        limpar.addActionListener(e -> limparFormulario());
        excluir.addActionListener(e -> excluirContato());
        return cartao;
    }

    private CartaoRetroPanel criarCartaoLista() {
        CartaoRetroPanel cartao = new CartaoRetroPanel();
        cartao.setLayout(new BorderLayout(10, 10));

        JPanel controles = new JPanel(new BorderLayout(8, 8));
        controles.setOpaque(false);
        CampoTextoRetro busca = campoBusca;
        busca.setToolTipText("Busca imediata por nome");
        controles.add(busca, BorderLayout.NORTH);

        BotaoRetro todos = new BotaoRetro("TODOS", PaletaProsa.CARTAO);
        BotaoRetro favoritos = new BotaoRetro("FAVORITOS ★", PaletaProsa.CARTAO);
        BotaoRetro porCategoria = new BotaoRetro("POR CATEGORIA", PaletaProsa.CARTAO);
        BotaoRetro favoritar = new BotaoRetro("★ FAVORITAR", PaletaProsa.OLIVA);
        for (BotaoRetro botao : new BotaoRetro[]{todos, favoritos, porCategoria, favoritar}) {
            botao.setFont(new Font("Monospaced", Font.BOLD, 11));
        }
        JPanel filtros = new JPanel(new java.awt.GridLayout(2, 3, 7, 5));
        filtros.setOpaque(false);
        filtros.add(todos);
        filtros.add(favoritos);
        filtros.add(porCategoria);
        filtros.add(filtroCategoria);
        filtros.add(favoritar);
        filtros.add(new JLabel());
        controles.add(filtros, BorderLayout.CENTER);
        JPanel cabecalho = new JPanel(new BorderLayout(8, 8));
        cabecalho.setOpaque(false);
        cabecalho.add(tituloCartao("CONTATOS CADASTRADOS"), BorderLayout.NORTH);
        cabecalho.add(controles, BorderLayout.CENTER);
        cartao.add(cabecalho, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createLineBorder(PaletaProsa.PRETO, 2));
        scroll.getViewport().setBackground(PaletaProsa.CAMPO);
        cartao.add(scroll, BorderLayout.CENTER);

        JLabel dica = new JLabel("Selecione uma linha para carregar o contato no formulário.");
        dica.setFont(new Font("Monospaced", Font.PLAIN, 12));
        cartao.add(dica, BorderLayout.SOUTH);

        todos.addActionListener(e -> { filtro = Filtro.TODOS; atualizarTabela(); });
        favoritos.addActionListener(e -> { filtro = Filtro.FAVORITOS; atualizarTabela(); });
        porCategoria.addActionListener(e -> { filtro = Filtro.CATEGORIA; atualizarTabela(); });
        filtroCategoria.addActionListener(e -> { if (filtro == Filtro.CATEGORIA) atualizarTabela(); });
        favoritar.addActionListener(e -> alternarFavoritoSelecionado());
        return cartao;
    }

    private JLabel tituloCartao(String texto) {
        JLabel titulo = new JLabel(texto, SwingConstants.CENTER);
        titulo.setFont(new Font("Monospaced", Font.BOLD, 16));
        titulo.setForeground(PaletaProsa.VERDE_TEXTO);
        return titulo;
    }

    private void adicionarCampo(JPanel painel, String rotulo, Component campo, int linha) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = linha;
        c.gridx = 0;
        c.weightx = 0;
        c.anchor = GridBagConstraints.NORTHWEST;
        c.insets = new Insets(4, 2, 4, 8);
        JLabel label = new JLabel(rotulo);
        label.setFont(new Font("Monospaced", Font.BOLD, 12));
        painel.add(label, c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 0, 4, 0);
        if (campo instanceof JScrollPane) c.weighty = 1;
        painel.add(campo, c);
    }

    private void estilizarAreaObservacoes() {
        campoObservacoes.setFont(PaletaProsa.FONTE);
        campoObservacoes.setForeground(PaletaProsa.PRETO);
        campoObservacoes.setBackground(PaletaProsa.CAMPO);
        campoObservacoes.setLineWrap(true);
        campoObservacoes.setWrapStyleWord(true);
        campoObservacoes.setBorder(BorderFactory.createEmptyBorder(7, 9, 7, 9));
    }

    private void configurarTabela() {
        tabela.setFont(new Font("Monospaced", Font.PLAIN, 12));
        tabela.setForeground(PaletaProsa.PRETO);
        tabela.setBackground(PaletaProsa.CAMPO);
        tabela.setSelectionBackground(PaletaProsa.OLIVA);
        tabela.setSelectionForeground(PaletaProsa.PRETO);
        tabela.setGridColor(PaletaProsa.PRETO);
        tabela.setRowHeight(28);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setAutoCreateRowSorter(true);
        JTableHeader cabecalho = tabela.getTableHeader();
        cabecalho.setFont(new Font("Monospaced", Font.BOLD, 12));
        cabecalho.setBackground(PaletaProsa.OLIVA);
        cabecalho.setForeground(PaletaProsa.PRETO);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(48);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(35);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(150);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(125);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(170);
        tabela.getColumnModel().getColumn(5).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(6).setPreferredWidth(150);
    }

    private void configurarEventos() {
        campoBusca.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { atualizarTabela(); }
            @Override public void removeUpdate(DocumentEvent e) { atualizarTabela(); }
            @Override public void changedUpdate(DocumentEvent e) { atualizarTabela(); }
        });
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int linha = tabela.getSelectedRow();
            if (linha < 0) return;
            int linhaModelo = tabela.convertRowIndexToModel(linha);
            if (linhaModelo >= 0 && linhaModelo < contatosExibidos.size()) preencherFormulario(contatosExibidos.get(linhaModelo));
        });
    }

    private void carregarContatos() {
        try {
            contatos = controller.listarContatos();
            atualizarTabela();
        } catch (SQLException e) { mostrarErro("Não foi possível carregar os contatos.\n" + e.getMessage()); }
    }

    private void atualizarTabela() {
        String termo = campoBusca.getText().trim().toLowerCase(Locale.ROOT);
        String categoriaSelecionada = (String) filtroCategoria.getSelectedItem();
        modeloTabela.setRowCount(0);
        contatosExibidos.clear();
        for (Contato contato : contatos) {
            if (filtro == Filtro.FAVORITOS && !contato.isFavorito()) continue;
            if (filtro == Filtro.CATEGORIA
                    && !nuloComoVazio(contato.getCategoria()).equalsIgnoreCase(nuloComoVazio(categoriaSelecionada))) continue;
            if (!nuloComoVazio(contato.getNome()).toLowerCase(Locale.ROOT).contains(termo)) continue;
            contatosExibidos.add(contato);
            modeloTabela.addRow(new Object[]{contato.getId(), contato.isFavorito() ? "★" : "",
                    contato.getNome(), contato.getCelular(), contato.getEmail(), contato.getCategoria(), contato.getEndereco()});
        }
    }

    private void preencherFormulario(Contato contato) {
        campoId.setText(String.valueOf(contato.getId()));
        campoNome.setText(nuloComoVazio(contato.getNome()));
        campoCelular.setText(nuloComoVazio(contato.getCelular()));
        campoEmail.setText(nuloComoVazio(contato.getEmail()));
        campoCategoria.setSelectedItem(contato.getCategoria());
        campoFavorito.setSelected(contato.isFavorito());
        campoEndereco.setText(nuloComoVazio(contato.getEndereco()));
        campoObservacoes.setText(nuloComoVazio(contato.getObservacoes()));
    }

    private void salvarContato() {
        String nome = campoNome.getText().trim();
        String celular = campoCelular.getText().trim();
        String email = campoEmail.getText().trim();
        if (!nomeValido(nome)) { mostrarAviso("Nome obrigatório: informe pelo menos 2 caracteres e não use somente números."); campoNome.requestFocus(); return; }
        if (!celularValido(celular)) { mostrarAviso("Celular obrigatório: use 8 a 15 dígitos e apenas caracteres de máscara permitidos."); campoCelular.requestFocus(); return; }
        if (!email.isBlank() && !emailValido(email)) { mostrarAviso("E-mail inválido. Verifique o @, o ponto após o @ e a ausência de espaços."); campoEmail.requestFocus(); return; }

        String categoria = (String) campoCategoria.getSelectedItem();
        Contato contato = new Contato(nome, celular, email, categoria, campoFavorito.isSelected(),
                vazioParaNull(campoEndereco.getText()), vazioParaNull(campoObservacoes.getText()));
        try {
            String id = campoId.getText().trim();
            boolean sucesso;
            String mensagem;
            if (id.isBlank()) {
                sucesso = controller.adicionarContato(contato);
                mensagem = "Contato salvo com sucesso.";
            } else {
                contato.setId(Integer.parseInt(id));
                sucesso = controller.atualizarContato(contato);
                mensagem = "Contato atualizado com sucesso.";
            }
            if (sucesso) { mostrarInfo(mensagem); limparFormulario(); carregarContatos(); }
            else mostrarAviso("Nenhum contato foi alterado.");
        } catch (SQLException | NumberFormatException e) { mostrarErro("Não foi possível salvar o contato.\n" + e.getMessage()); }
    }

    private void excluirContato() {
        String idTexto = campoId.getText().trim();
        if (idTexto.isBlank()) { mostrarAviso("Selecione um contato na tabela antes de excluir."); return; }
        try {
            int id = Integer.parseInt(idTexto);
            Contato contato = controller.pesquisarContatoPorId(id);
            if (contato == null) { mostrarAviso("Contato não encontrado."); limparFormulario(); carregarContatos(); return; }
            JTextArea detalhes = new JTextArea(detalhesContato(contato), 10, 38);
            detalhes.setEditable(false);
            detalhes.setLineWrap(true);
            detalhes.setWrapStyleWord(true);
            detalhes.setFont(PaletaProsa.FONTE);
            detalhes.setBackground(PaletaProsa.CARTAO);
            detalhes.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
            JPanel confirmacao = new JPanel(new BorderLayout(8, 8));
            confirmacao.add(new JLabel("Confira os dados antes da exclusão definitiva:"), BorderLayout.NORTH);
            confirmacao.add(new JScrollPane(detalhes), BorderLayout.CENTER);
            UIManager.put("OptionPane.messageFont", PaletaProsa.FONTE);
            int resposta = JOptionPane.showConfirmDialog(this, confirmacao, "Excluir contato",
                    JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (resposta != JOptionPane.YES_OPTION) return;
            if (controller.excluirContato(id)) { mostrarInfo("Contato excluído com sucesso."); limparFormulario(); carregarContatos(); }
            else mostrarAviso("Contato não encontrado.");
        } catch (SQLException | NumberFormatException e) { mostrarErro("Não foi possível excluir o contato.\n" + e.getMessage()); }
    }

    private void alternarFavoritoSelecionado() {
        String idTexto = campoId.getText().trim();
        if (idTexto.isBlank()) { mostrarAviso("Selecione um contato para alterar o favorito."); return; }
        try {
            int id = Integer.parseInt(idTexto);
            boolean novoEstado = !campoFavorito.isSelected();
            if (controller.alternarFavorito(id, novoEstado)) {
                campoFavorito.setSelected(novoEstado);
                carregarContatos();
            } else mostrarAviso("Contato não encontrado.");
        } catch (SQLException | NumberFormatException e) { mostrarErro("Não foi possível alterar o favorito.\n" + e.getMessage()); }
    }

    private void limparFormulario() {
        campoId.setText("");
        campoNome.setText("");
        campoCelular.setText("");
        campoEmail.setText("");
        campoCategoria.setSelectedIndex(0);
        campoFavorito.setSelected(false);
        campoEndereco.setText("");
        campoObservacoes.setText("");
        tabela.clearSelection();
        campoNome.requestFocusInWindow();
    }

    private String detalhesContato(Contato c) {
        return "ID: " + c.getId() + "\nNome: " + nuloComoVazio(c.getNome())
                + "\nCelular: " + nuloComoVazio(c.getCelular())
                + "\nE-mail: " + nuloComoVazio(c.getEmail())
                + "\nCategoria: " + nuloComoVazio(c.getCategoria())
                + "\nFavorito: " + (c.isFavorito() ? "Sim ★" : "Não")
                + "\nEndereço: " + nuloComoVazio(c.getEndereco())
                + "\nObservações: " + nuloComoVazio(c.getObservacoes());
    }

    private boolean nomeValido(String nome) {
        return nome.codePointCount(0, nome.length()) >= 2 && !nome.matches("\\p{N}+");
    }

    private boolean celularValido(String celular) {
        String digitos = celular.replaceAll("\\D", "");
        return celular.matches("[0-9()+\\- ]+") && digitos.length() >= 8 && digitos.length() <= 15;
    }

    private boolean emailValido(String email) { return email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"); }
    private String vazioParaNull(String valor) { return valor == null || valor.isBlank() ? null : valor.trim(); }
    private String nuloComoVazio(String valor) { return valor == null ? "" : valor; }

    private void mostrarInfo(String texto) { mostrarDialogo(texto, "Prosa Code", JOptionPane.INFORMATION_MESSAGE); }
    private void mostrarAviso(String texto) { mostrarDialogo(texto, "Verifique os dados", JOptionPane.WARNING_MESSAGE); }
    private void mostrarErro(String texto) { mostrarDialogo(texto, "Erro na operação", JOptionPane.ERROR_MESSAGE); }

    private void mostrarDialogo(String texto, String titulo, int tipo) {
        UIManager.put("OptionPane.messageFont", PaletaProsa.FONTE);
        JOptionPane.showMessageDialog(this, texto, titulo, tipo);
    }
}
