package br.edu.visao;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import br.edu.controle.AgendaController;
import br.edu.modelo.Contato;

public class AgendaView {

    private static final int LARGURA_CAIXA = 58;
    private static final String[] CATEGORIAS = {"Geral", "Família", "Amigos", "Trabalho"};
    private final Scanner sc;
    private AgendaController controller;
    private boolean entradaEncerrada;

    public AgendaView(Scanner sc) { this.sc = sc; }
    public void setController(AgendaController controller) { this.controller = controller; }

    public void mostrarInicializacao() {
        imprimirBorda('╔', '═', '╗');
        imprimirLinhaCaixa("PROSA CODE — AGENDA DE CONTATOS v6.1.0");
        imprimirBorda('╚', '═', '╝');
    }

    public void mostrarMenu() {
        System.out.println();
        imprimirBorda('╔', '═', '╗');
        imprimirLinhaCaixa("MENU PRINCIPAL");
        imprimirLinhaCaixa("1 - Cadastrar contato");
        imprimirLinhaCaixa("2 - Listar todos");
        imprimirLinhaCaixa("3 - Buscar contato");
        imprimirLinhaCaixa("4 - Detalhes completos (por ID)");
        imprimirLinhaCaixa("5 - Listar Favoritos (★)");
        imprimirLinhaCaixa("6 - Filtrar por Categoria");
        imprimirLinhaCaixa("7 - Favoritar / Desfavoritar");
        imprimirLinhaCaixa("8 - Editar contato");
        imprimirLinhaCaixa("9 - Excluir contato");
        imprimirLinhaCaixa("10 - Sobre a Prosa Code");
        imprimirLinhaCaixa("0 - Sair");
        imprimirBorda('╚', '═', '╝');
    }

    private void imprimirBorda(char esquerda, char preenchimento, char direita) {
        System.out.print(esquerda);
        System.out.print(String.valueOf(preenchimento).repeat(LARGURA_CAIXA + 2));
        System.out.println(direita);
    }

    private void imprimirLinhaCaixa(String texto) {
        System.out.println(String.format("║ %-" + LARGURA_CAIXA + "s ║", limitar(texto, LARGURA_CAIXA)));
    }

    private String lerLinha(String prompt) {
        System.out.print(prompt);
        if (!sc.hasNextLine()) {
            entradaEncerrada = true;
            return "";
        }
        return sc.nextLine().trim();
    }

    private int lerInteiro(String prompt) {
        try { return Integer.parseInt(lerLinha(prompt)); }
        catch (NumberFormatException e) { return -1; }
    }

    public int selecionarOpcao() { return lerInteiro("Escolha uma opção: "); }

    private int selecionarTipoPesquisa() {
        System.out.println();
        imprimirBorda('╔', '═', '╗');
        imprimirLinhaCaixa("LOCALIZAR CONTATO");
        imprimirLinhaCaixa("1 - Buscar por ID");
        imprimirLinhaCaixa("2 - Buscar por nome");
        imprimirLinhaCaixa("0 - Voltar");
        imprimirBorda('╚', '═', '╝');
        return lerInteiro("Escolha uma opção: ");
    }

    public void iniciar() {
        mostrarInicializacao();
        while (true) {
            mostrarMenu();
            switch (selecionarOpcao()) {
                case 1 -> executarInclusao();
                case 2 -> executarListagem();
                case 3 -> executarPesquisa();
                case 4 -> executarDetalhes();
                case 5 -> executarListagemFavoritos();
                case 6 -> executarFiltroCategoria();
                case 7 -> executarAlternanciaFavorito();
                case 8 -> executarAtualizacao();
                case 9 -> executarExclusao();
                case 10 -> mostrarSobre();
                case 0 -> { executarSaida(); return; }
                default -> mostrarMensagem("Opção inválida. Digite 0 ou uma opção de 1 a 10.");
            }
            if (entradaEncerrada) break;
        }
        mostrarEncerramento();
    }

    public void mostrarEncerramento() { System.out.println("\nAgenda encerrada. Até a próxima!"); }

    public void mostrarSobre() {
        System.out.println();
        System.out.println("PROSA CODE — AGENDA DE CONTATOS v6.1.0");
        System.out.println("Java 21 | MVC + DAO | JDBC + MySQL");
        System.out.println("Contatos com categorias, favoritos e informações complementares.");
        System.out.println();
    }

    public void executarInclusao() {
        Contato contato = lerContato();
        if (contato == null) return;
        try { mostrarMensagem(controller.adicionarContato(contato) ? "Contato cadastrado." : "Cadastro não realizado."); }
        catch (SQLException e) { mostrarErroBanco("cadastrar contato", e); }
    }

    public void executarListagem() {
        try { mostrarContatos(controller.listarContatos()); }
        catch (SQLException e) { mostrarErroBanco("listar contatos", e); }
    }

    public void executarPesquisa() {
        int tipo = selecionarTipoPesquisa();
        if (tipo == 0) return;
        try {
            if (tipo == 1) mostrarResultadoPesquisa(controller.pesquisarContatoPorId(lerIdContato()));
            else if (tipo == 2) {
                String nome = lerLinha("Nome ou parte do nome: ");
                if (nome.isBlank()) { mostrarMensagem("Informe um nome para pesquisar."); return; }
                mostrarContatos(controller.pesquisarContatosPorNome(nome));
            } else mostrarMensagem("Opção inválida.");
        } catch (SQLException e) { mostrarErroBanco("pesquisar contato", e); }
    }

    private Contato localizarContato() throws SQLException {
        int tipo = selecionarTipoPesquisa();
        if (tipo == 1) {
            int id = lerIdContato();
            if (id <= 0) { mostrarMensagem("ID inválido."); return null; }
            Contato contato = controller.pesquisarContatoPorId(id);
            if (contato == null) mostrarMensagem("Contato não encontrado.");
            return contato;
        }
        if (tipo == 2) {
            String nome = lerLinha("Nome ou parte do nome: ");
            if (nome.isBlank()) { mostrarMensagem("Informe um nome para pesquisar."); return null; }
            List<Contato> encontrados = controller.pesquisarContatosPorNome(nome);
            mostrarContatos(encontrados);
            if (encontrados.isEmpty()) return null;
            int id = lerIdContato();
            Contato contato = encontrados.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
            if (contato == null) mostrarMensagem("ID não encontrado nos resultados.");
            return contato;
        }
        if (tipo != 0) mostrarMensagem("Opção inválida.");
        return null;
    }

    public void executarAtualizacao() {
        try {
            int id = lerIdContato();
            if (id <= 0) { mostrarMensagem("ID inválido."); return; }
            Contato contato = controller.pesquisarContatoPorId(id);
            if (contato == null) {
                mostrarMensagem("Contato não encontrado para o ID informado.");
                return;
            }
            mostrarDetalhes(contato);
            Contato dados = lerDadosAtualizacao(contato);
            if (dados == null) return;
            mostrarMensagem(controller.atualizarContato(dados) ? "Contato atualizado." : "Nenhuma alteração realizada.");
        } catch (SQLException e) { mostrarErroBanco("atualizar contato", e); }
    }

    public void executarExclusao() {
        try {
            int id = lerIdContato();
            if (id <= 0) { mostrarMensagem("ID inválido."); return; }
            Contato contato = controller.pesquisarContatoPorId(id);
            if (contato == null) {
                mostrarMensagem("Contato não encontrado para o ID informado.");
                return;
            }
            mostrarDetalhes(contato);
            String confirmacao = lerLinha("É este contato que você pretende excluir definitivamente? (S/N): ");
            if (!confirmacao.equalsIgnoreCase("S") && !confirmacao.equalsIgnoreCase("SIM")) {
                mostrarMensagem("Exclusão cancelada. Nenhum dado foi removido.");
                return;
            }
            mostrarMensagem(controller.excluirContato(contato.getId())
                    ? "Contato excluído com sucesso!" : "Contato não encontrado para o ID informado.");
        } catch (SQLException e) { mostrarErroBanco("excluir contato", e); }
    }

    public Contato lerContato() { return lerDadosContato("CADASTRAR CONTATO"); }

    private Contato lerDadosContato(String titulo) {
        System.out.println();
        imprimirBorda('╔', '═', '╗');
        imprimirLinhaCaixa(titulo);
        imprimirBorda('╚', '═', '╝');
        String nome = lerNome(null, false);
        if (entradaEncerrada) return null;
        String celular = lerCelular(null, false);
        if (entradaEncerrada) return null;
        String email = lerEmail(null, false);
        if (entradaEncerrada) return null;
        String categoria = lerCategoria(null, false);
        if (entradaEncerrada) return null;
        boolean favorito = lerFavorito(false, false);
        if (entradaEncerrada) return null;
        String endereco = lerLinha("Endereço/cidade (opcional): ");
        if (entradaEncerrada) return null;
        String observacoes = lerLinha("Observações (opcional): ");
        if (entradaEncerrada) return null;
        return new Contato(nome, celular, email, categoria, favorito, vazioParaNull(endereco), vazioParaNull(observacoes));
    }

    private Contato lerDadosAtualizacao(Contato atual) {
        System.out.println();
        imprimirBorda('╔', '═', '╗');
        imprimirLinhaCaixa("EDITAR CONTATO — Enter mantém o valor atual");
        imprimirBorda('╚', '═', '╝');
        String nome = lerNome(atual.getNome(), true);
        if (entradaEncerrada) return null;
        String celular = lerCelular(atual.getCelular(), true);
        if (entradaEncerrada) return null;
        String email = lerEmail(atual.getEmail(), true);
        if (entradaEncerrada) return null;
        String categoria = lerCategoria(atual.getCategoria(), true);
        if (entradaEncerrada) return null;
        boolean favorito = lerFavorito(atual.isFavorito(), true);
        if (entradaEncerrada) return null;
        String endereco = lerValorAtual("Endereço", atual.getEndereco(), true);
        if (entradaEncerrada) return null;
        String observacoes = lerValorAtual("Observações", atual.getObservacoes(), true);
        if (entradaEncerrada) return null;
        return new Contato(atual.getId(), nome, celular, email, categoria, favorito,
                vazioParaNull(endereco), vazioParaNull(observacoes));
    }

    private String lerNome(String valorAtual, boolean permitirManter) {
        while (!entradaEncerrada) {
            String instrucao = permitirManter ? "Enter para manter" : "obrigatório";
            String informado = lerLinha("Nome [" + nuloComoVazio(valorAtual) + "] (" + instrucao + "): ");
            if (entradaEncerrada) return valorAtual;
            if (permitirManter && informado.isBlank()) return valorAtual;
            boolean apenasNumeros = !informado.isBlank() && informado.matches("\\p{N}+");
            if (informado.codePointCount(0, informado.length()) >= 2 && !apenasNumeros) return informado;
            mostrarMensagem("Nome inválido: informe ao menos 2 caracteres e não use somente números.");
        }
        return valorAtual;
    }

    private String lerCelular(String valorAtual, boolean permitirManter) {
        while (!entradaEncerrada) {
            String instrucao = permitirManter ? "Enter para manter" : "obrigatório";
            String informado = lerLinha("Celular [" + nuloComoVazio(valorAtual) + "] (" + instrucao + "): ");
            if (entradaEncerrada) return valorAtual;
            if (permitirManter && informado.isBlank()) return valorAtual;
            String digitos = informado.replaceAll("\\D", "");
            boolean mascaraValida = informado.matches("[0-9()+\\- ]+");
            if (mascaraValida && digitos.length() >= 8 && digitos.length() <= 15) return informado;
            mostrarMensagem("Celular inválido: use apenas dígitos e máscara, com 8 a 15 dígitos numéricos.");
        }
        return valorAtual;
    }

    private String lerEmail(String valorAtual, boolean permitirManter) {
        while (!entradaEncerrada) {
            String instrucao = permitirManter ? "Enter para manter" : "opcional";
            String informado = lerLinha("E-mail [" + nuloComoVazio(valorAtual) + "] (" + instrucao + "): ");
            if (entradaEncerrada) return valorAtual;
            if (informado.isBlank()) return permitirManter ? valorAtual : "";
            if (informado.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) return informado;
            mostrarMensagem("E-mail inválido. Informe um endereço com @ e domínio contendo ponto, sem espaços.");
        }
        return valorAtual;
    }

    private boolean lerFavorito(boolean valorAtual, boolean permitirManter) {
        while (!entradaEncerrada) {
            String atual = valorAtual ? "Sim" : "Não";
            String instrucao = permitirManter ? "Enter para manter; S/N" : "S/N; Enter para N";
            String informado = lerLinha("Favorito [" + atual + "] (" + instrucao + "): ");
            if (entradaEncerrada) return valorAtual;
            if (informado.isBlank()) return permitirManter && valorAtual;
            if (informado.equalsIgnoreCase("S") || informado.equalsIgnoreCase("SIM")) return true;
            if (informado.equalsIgnoreCase("N") || informado.equalsIgnoreCase("NAO")
                    || informado.equalsIgnoreCase("NÃO")) return false;
            mostrarMensagem("Opção inválida. Digite S, SIM, N, NAO ou NÃO.");
        }
        return valorAtual;
    }

    private String lerCategoria(String valorAtual, boolean permitirManter) {
        while (!entradaEncerrada) {
            imprimirBorda('╔', '═', '╗');
            imprimirLinhaCaixa("CATEGORIAS");
            imprimirLinhaCaixa("1 - Geral");
            imprimirLinhaCaixa("2 - Família");
            imprimirLinhaCaixa("3 - Amigos");
            imprimirLinhaCaixa("4 - Trabalho");
            imprimirBorda('╚', '═', '╝');
            String instrucao = permitirManter ? "Enter para manter" : "Enter para Geral";
            String escolha = lerLinha("Categoria [" + (valorAtual == null ? "Geral" : valorAtual) + "] (" + instrucao + "): ");
            if (entradaEncerrada) return valorAtual == null ? "Geral" : valorAtual;
            if (escolha.isBlank()) return permitirManter && valorAtual != null ? valorAtual : "Geral";
            if (escolha.length() == 1 && escolha.charAt(0) >= '1' && escolha.charAt(0) <= '4') {
                return CATEGORIAS[escolha.charAt(0) - '1'];
            }
            mostrarMensagem("Categoria inválida. Escolha somente 1, 2, 3 ou 4.");
        }
        return valorAtual == null ? "Geral" : valorAtual;
    }

    private String lerValorAtual(String campo, String valorAtual, boolean permitirLimpar) {
        String exibicao = valorAtual == null || valorAtual.isBlank() ? "-" : valorAtual;
        String instrucao = permitirLimpar ? "Enter para manter; - para limpar" : "Enter para manter";
        String informado = lerLinha(campo + " [" + exibicao + "] (" + instrucao + "): ");
        if (informado.isBlank()) return valorAtual;
        return permitirLimpar && informado.equals("-") ? null : informado;
    }

    private String lerCategoria() {
        return lerCategoria(null, false);
    }

    private String vazioParaNull(String valor) { return valor == null || valor.isBlank() ? null : valor; }
    private int lerIdContato() { return lerInteiro("ID do contato: "); }

    private void executarListagemFavoritos() {
        try { mostrarContatos(controller.listarFavoritos()); }
        catch (SQLException e) { mostrarErroBanco("listar favoritos", e); }
    }

    private void executarFiltroCategoria() {
        String categoria = lerCategoria();
        try { mostrarContatos(controller.listarPorCategoria(categoria)); }
        catch (SQLException e) { mostrarErroBanco("filtrar por categoria", e); }
    }

    private void executarAlternanciaFavorito() {
        int id = lerIdContato();
        if (id <= 0) { mostrarMensagem("ID inválido."); return; }
        try {
            Contato contato = controller.pesquisarContatoPorId(id);
            if (contato == null) { mostrarMensagem("Contato não encontrado."); return; }
            boolean novoEstado = !contato.isFavorito();
            if (controller.alternarFavorito(id, novoEstado))
                mostrarMensagem(novoEstado ? "Contato marcado como favorito ★." : "Contato removido dos favoritos.");
            else mostrarMensagem("Não foi possível atualizar o favorito.");
        } catch (SQLException e) { mostrarErroBanco("alterar favorito", e); }
    }

    private void executarDetalhes() {
        int id = lerIdContato();
        if (id <= 0) { mostrarMensagem("ID inválido."); return; }
        try { mostrarDetalhes(controller.pesquisarContatoPorId(id)); }
        catch (SQLException e) { mostrarErroBanco("consultar detalhes", e); }
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println();
        System.out.println(mensagem);
        System.out.println();
    }

    private void mostrarErroBanco(String operacao, SQLException e) {
        System.err.println();
        System.err.println("Falha ao " + operacao + ". Verifique a conexão e tente novamente.");
        System.err.println("Detalhe: " + e.getMessage());
        System.err.println();
    }

    public void mostrarContatos(List<Contato> contatos) {
        System.out.println("\nCONTATOS");
        System.out.println("+-------+-----+----------------------+-----------------+---------------------------+--------------+");
        if (contatos == null || contatos.isEmpty()) { mostrarMensagem("Nenhum contato encontrado."); return; }
        System.out.printf("| %-5s | %-3s | %-20s | %-15s | %-25s | %-12s |%n", "ID", "FAV", "NOME", "CELULAR", "E-MAIL", "CATEGORIA");
        System.out.println("+-------+-----+----------------------+-----------------+---------------------------+--------------+");
        for (Contato c : contatos) {
            System.out.printf("| %-5s | %-3s | %-20s | %-15s | %-25s | %-12s |%n", c.getId(), c.isFavorito() ? "★" : "-",
                    limitar(c.getNome(), 20), limitar(c.getCelular(), 15), limitar(c.getEmail(), 25), limitar(c.getCategoria(), 12));
        }
        System.out.println("+-------+-----+----------------------+-----------------+---------------------------+--------------+");
    }

    private String limitar(String texto, int largura) {
        if (texto == null) return "";
        int pontos = texto.codePointCount(0, texto.length());
        if (pontos <= largura) return texto;
        return texto.substring(0, texto.offsetByCodePoints(0, largura - 3)) + "...";
    }

    public void mostrarResultadoPesquisa(Contato contato) {
        if (contato == null) mostrarMensagem("Contato não encontrado.");
        else mostrarContatos(List.of(contato));
    }

    private void mostrarDetalhes(Contato c) {
        if (c == null) { mostrarMensagem("Contato não encontrado."); return; }
        System.out.println();
        imprimirBorda('╔', '═', '╗');
        imprimirLinhaCaixa("DETALHES COMPLETOS DO CONTATO");
        imprimirBorda('╠', '═', '╣');
        imprimirConteudoCompleto("ID: " + c.getId() + " | Favorito: " + (c.isFavorito() ? "★ Sim" : "Não"));
        imprimirConteudoCompleto("Nome: " + nuloComoVazio(c.getNome()));
        imprimirConteudoCompleto("Celular: " + nuloComoVazio(c.getCelular()));
        imprimirConteudoCompleto("E-mail: " + nuloComoVazio(c.getEmail()));
        imprimirConteudoCompleto("Categoria: " + nuloComoVazio(c.getCategoria()));
        imprimirConteudoCompleto("Endereço: " + nuloComoVazio(c.getEndereco()));
        imprimirConteudoCompleto("Observações: " + nuloComoVazio(c.getObservacoes()));
        imprimirBorda('╚', '═', '╝');
    }

    private void imprimirConteudoCompleto(String texto) {
        if (texto.isEmpty()) { imprimirLinhaCaixa(""); return; }
        int inicio = 0;
        int total = texto.codePointCount(0, texto.length());
        while (inicio < total) {
            int fim = Math.min(inicio + LARGURA_CAIXA, total);
            String parte = texto.substring(texto.offsetByCodePoints(0, inicio), texto.offsetByCodePoints(0, fim));
            System.out.println(String.format("║ %-" + LARGURA_CAIXA + "s ║", parte));
            inicio = fim;
        }
    }

    private String nuloComoVazio(String valor) { return valor == null ? "" : valor; }

    public boolean confirmarCriacaoBanco() {
        return lerLinha("O banco dbAgenda não existe. Deseja criá-lo? (S/N): ").equalsIgnoreCase("S");
    }
    public boolean confirmarCriacaoTabela() {
        return lerLinha("A tabela tbContato não existe. Deseja criá-la? (S/N): ").equalsIgnoreCase("S");
    }
    public boolean executarSaida() { mostrarEncerramento(); return true; }
}
