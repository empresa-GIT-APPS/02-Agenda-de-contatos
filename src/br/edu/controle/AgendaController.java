package br.edu.controle;

import java.sql.SQLException;
import java.util.List;

import br.edu.dao.ContatoDAO;
import br.edu.modelo.Contato;

public class AgendaController {

    private final ContatoDAO dao;

    public AgendaController(ContatoDAO dao) {
        this.dao = dao;
    }

    public boolean adicionarContato(Contato contato) throws SQLException {
        return dao.adicionar(contato);
    }

    public List<Contato> listarContatos() throws SQLException {
        return dao.listar();
    }

    public Contato pesquisarContatoPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public List<Contato> pesquisarContatosPorNome(String nome) throws SQLException {
        return dao.buscarPorNome(nome);
    }

    public List<Contato> listarFavoritos() throws SQLException { return dao.listarFavoritos(); }

    public List<Contato> listarPorCategoria(String categoria) throws SQLException {
        return dao.listarPorCategoria(categoria);
    }

    public boolean alternarFavorito(int id, boolean favorito) throws SQLException {
        return dao.alternarFavorito(id, favorito);
    }

    public boolean atualizarContato(Contato contato) throws SQLException {
        return dao.atualizar(contato);
    }

    public boolean excluirContato(int id) throws SQLException {
        return dao.excluir(id);
    }

    public int excluirContatos(List<Integer> ids) throws SQLException {
        return dao.excluirVarios(ids);
    }
}
