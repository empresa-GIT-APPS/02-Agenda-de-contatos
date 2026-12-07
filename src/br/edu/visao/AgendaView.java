package br.edu.visao;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import br.edu.controle.AgendaController;
import br.edu.modelo.Contato;

public class AgendaView {

    private final Scanner sc;
    private AgendaController controller;

    public AgendaView(Scanner sc) {
        this.sc = sc;
    }

    public void setController(AgendaController controller) {
        this.controller = controller;
    }

    public void mostrarInicializacao() {
        System.out.println("================================");
        System.out.println("       AGENDA DE CONTATOS       ");
        System.out.println("================================");
        System.out.println("Versão: v6.0.0");
    }

    public void mostrarMenu() {
        System.out.println("\n1 - Adicionar contato");
        System.out.println("2 - Listar contatos");
        System.out.println("3 - Procurar contato");
        System.out.println("4 - Alterar contato");
        System.out.println("5 - Excluir contato");
        System.out.println("6 - Sair");
        System.out.println("7 - Sobre");
    }

    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int selecionarOpcao() {
        return lerInteiro("Escolha uma opção: ");
    }

    private int selecionarTipoPesquisa() {
        System.out.println("\n=== LOCALIZAR CONTATO ===");
        System.out.println("1 - Buscar por ID");
        System.out.println("2 - Buscar por nome");
        System.out.println("0 - Voltar");
        return lerInteiro("Escolha uma opção: ");
    }

    private int lerIdContato() {
        return lerInteiro("Informe o ID do contato: ");
    }

    public void iniciar() {
        mostrarInicializacao();
        while (true) {
            mostrarMenu();
            switch (selecionarOpcao()) {
                case 1 -> executarInclusao();
                case 2 -> executarListagem();
                case 3 -> executarPesquisa();
                case 4 -> executarAtualizacao();
                case 5 -> executarExclusao();
                case 6 -> {
                    executarSaida();
                    return;
                }
                case 7 -> mostrarSobre();
                default -> mostrarMensagem("Opção inválida. Digite um número de 1 a 7.");
            }
        }
    }

    public void mostrarEncerramento() {
        System.out.println("\nEncerrando a Agenda de Contatos. Até a próxima!");
    }

    public void mostrarSobre() {
        System.out.println("\n=== SOBRE O SISTEMA ===");
        System.out.println("Aplicação: Agenda de Contatos — Prosa Code");
        System.out.println("Versão: v6.0.0");
        System.out.println("Linguagem: Java");
        System.out.println("Arquitetura: MVC");
        System.out.println("Persistência: DAO / JDBC / MySQL");
    }

    public void executarInclusao() {
        Contato contato = lerContato();
        if (contato == null) {
            return;
        }
        try {
            mostrarMensagem(controller.adicionarContato(contato)
                    ? "Contato adicionado com sucesso!"
                    : "Não foi possível adicionar o contato.");
        } catch (SQLException e) {
            mostrarErroBanco("adicionar contato", e);
        }
    }

    public void executarListagem() {
        try {
            mostrarContatos(controller.listarContatos());
        } catch (SQLException e) {
            mostrarErroBanco("listar contatos", e);
        }
    }

    public void executarPesquisa() {
        int tipo = selecionarTipoPesquisa();
        if (tipo == 0) {
            return;
        }
        try {
            if (tipo == 1) {
                int id = lerIdContato();
                if (id <= 0) {
                    mostrarMensagem("ID inválido.");
                    return;
                }
                mostrarResultadoPesquisa(controller.pesquisarContatoPorId(id));
            } else if (tipo == 2) {
                String nome = lerNomePesquisa();
                if (nome.isBlank()) {
                    mostrarMensagem("O nome da pesquisa não pode ficar vazio.");
                    return;
                }
                mostrarContatos(controller.pesquisarContatosPorNome(nome));
            } else {
                mostrarMensagem("Opção inválida.");
            }
        } catch (SQLException e) {
            mostrarErroBanco("pesquisar contato", e);
        }
    }

    private Contato localizarContato() throws SQLException {
        int tipo = selecionarTipoPesquisa();
        if (tipo == 0) {
            return null;
        }
        if (tipo == 1) {
            int id = lerIdContato();
            if (id <= 0) {
                mostrarMensagem("ID inválido.");
                return null;
            }
            Contato contato = controller.pesquisarContatoPorId(id);
            mostrarResultadoPesquisa(contato);
            return contato;
        }
        if (tipo != 2) {
            mostrarMensagem("Opção inválida.");
            return null;
        }

        String nome = lerNomePesquisa();
        if (nome.isBlank()) {
            mostrarMensagem("O nome da pesquisa não pode ficar vazio.");
            return null;
        }
        List<Contato> encontrados = controller.pesquisarContatosPorNome(nome);
        if (encontrados.isEmpty()) {
            mostrarMensagem("Nenhum contato encontrado.");
            return null;
        }
        mostrarContatos(encontrados);
        int id = lerIdContato();
        return encontrados.stream().filter(contato -> contato.getId() == id).findFirst()
                .orElseGet(() -> {
                    mostrarMensagem("ID não encontrado nos resultados.");
                    return null;
                });
    }

    public void executarAtualizacao() {
        try {
            Contato contato = localizarContato();
            if (contato == null) {
                return;
            }
            Contato dados = lerDadosAtualizacao();
            if (dados == null) {
                return;
            }
            contato.setNome(dados.getNome());
            contato.setCelular(dados.getCelular());
            contato.setEmail(dados.getEmail());
            mostrarMensagem(controller.atualizarContato(contato)
                    ? "Contato atualizado com sucesso!"
                    : "Não foi possível atualizar o contato.");
        } catch (SQLException e) {
            mostrarErroBanco("atualizar contato", e);
        }
    }

    public void executarExclusao() {
        try {
            Contato contato = localizarContato();
            if (contato == null) {
                return;
            }
            if (!confirmarExclusao()) {
                mostrarMensagem("Exclusão cancelada.");
                return;
            }
            mostrarMensagem(controller.excluirContato(contato.getId())
                    ? "Contato excluído com sucesso!"
                    : "Não foi possível excluir o contato.");
        } catch (SQLException e) {
            mostrarErroBanco("excluir contato", e);
        }
    }

    public Contato lerContato() {
        System.out.println("\n=== ADICIONAR CONTATO ===");
        System.out.print("Digite o nome: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) {
            mostrarMensagem("O nome é obrigatório.");
            return null;
        }
        System.out.print("Digite o celular: ");
        String celular = sc.nextLine().trim();
        System.out.print("Digite o e-mail (opcional): ");
        String email = sc.nextLine().trim();
        return new Contato(nome, celular, email);
    }

    private String lerNomePesquisa() {
        System.out.print("Informe o nome ou parte do nome: ");
        return sc.nextLine().trim();
    }

    public Contato lerDadosAtualizacao() {
        System.out.println("\n=== NOVOS DADOS ===");
        System.out.print("Novo nome: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) {
            mostrarMensagem("O nome é obrigatório. Atualização cancelada.");
            return null;
        }
        System.out.print("Novo celular: ");
        String celular = sc.nextLine().trim();
        System.out.print("Novo e-mail (opcional): ");
        String email = sc.nextLine().trim();
        return new Contato(nome, celular, email);
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    private void mostrarErroBanco(String operacao, SQLException e) {
        mostrarMensagem("Erro ao " + operacao + ": " + e.getMessage());
    }

    public void mostrarContatos(List<Contato> contatos) {
        System.out.println("\n=== LISTA DE CONTATOS ===");
        if (contatos == null || contatos.isEmpty()) {
            mostrarMensagem("Nenhum contato encontrado.");
            return;
        }
        for (Contato contato : contatos) {
            System.out.println("---------------------------------");
            System.out.println(contato);
        }
    }

    public void mostrarResultadoPesquisa(Contato contato) {
        if (contato == null) {
            mostrarMensagem("Contato não encontrado.");
            return;
        }
        System.out.println("\nContato encontrado:");
        System.out.println(contato);
    }

    public boolean confirmarExclusao() {
        System.out.print("Deseja realmente excluir? (S/N): ");
        return sc.nextLine().trim().equalsIgnoreCase("S");
    }

    public boolean executarSaida() {
        mostrarEncerramento();
        return true;
    }

    public boolean confirmarCriacaoBanco() {
        System.out.print("O banco dbAgenda não existe. Deseja criá-lo? (S/N): ");
        return sc.nextLine().trim().equalsIgnoreCase("S");
    }

    public boolean confirmarCriacaoTabela() {
        System.out.print("A tabela tbContato não existe. Deseja criá-la? (S/N): ");
        return sc.nextLine().trim().equalsIgnoreCase("S");
    }
}
