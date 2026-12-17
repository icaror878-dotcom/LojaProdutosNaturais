
package controller;

import dao.ProdutoDAO;
import java.util.List;
import models.Produto;

public class ProdutoController {

    private final ProdutoDAO produtoDAO;

    public ProdutoController() {
        produtoDAO = new ProdutoDAO();
    }

    public boolean salvar(Produto produto) {
        return produtoDAO.salvar(produto);
    }

    public List<Produto> listarTodos() {
        return produtoDAO.listarTodos();
    }

    public List<Produto> pesquisarPorNome(String nome) {
        return produtoDAO.pesquisarPorNome(nome);
    }

    public Produto buscarPorId(int id) {
        return produtoDAO.buscarPorId(id);
    }

    public boolean editar(Produto produto) {
        return produtoDAO.editar(produto);
    }

    public boolean excluir(int id) {
        return produtoDAO.excluir(id);
    }
}
