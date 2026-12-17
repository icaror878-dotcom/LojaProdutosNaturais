
package dao;

import database.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import models.Produto;

public class ProdutoDAO {

    // CADASTRAR PRODUTO
    public boolean salvar(Produto produto) {

        String sql = "INSERT INTO produtos "
                + "(nome, categoria, preco_venda, quantidade_estoque) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco.");
            }

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setDouble(3, produto.getPrecoVenda());
            stmt.setInt(4, produto.getQuantidadeEstoque());

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                JOptionPane.showMessageDialog(null,
                        "Produto cadastrado com sucesso!");
                return true;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar produto: " + e.getMessage());
        }

        return false;
    }

    // LISTAR TODOS OS PRODUTOS
    public List<Produto> listarTodos() {

        String sql = "SELECT * FROM produtos ORDER BY id_produto ASC";

        List<Produto> lista = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Produto p = new Produto(
                        rs.getInt("id_produto"),
                        rs.getString("nome"),
                        rs.getString("categoria"),
                        rs.getDouble("preco_venda"),
                        rs.getInt("quantidade_estoque")
                );

                lista.add(p);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao listar produtos: " + e.getMessage());
        }

        return lista;
    }

    // PESQUISAR PRODUTO PELO NOME
    public List<Produto> pesquisarPorNome(String termoPesquisa) {

        String sql = "SELECT * FROM produtos "
                + "WHERE nome LIKE ? ORDER BY nome ASC";

        List<Produto> lista = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + termoPesquisa + "%");

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Produto p = new Produto(
                            rs.getInt("id_produto"),
                            rs.getString("nome"),
                            rs.getString("categoria"),
                            rs.getDouble("preco_venda"),
                            rs.getInt("quantidade_estoque")
                    );

                    lista.add(p);
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao pesquisar produtos: " + e.getMessage());
        }

        return lista;
    }

    // BUSCAR PRODUTO PELO ID
    public Produto buscarPorId(int idProduto) {

        String sql = "SELECT * FROM produtos WHERE id_produto = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProduto);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    return new Produto(
                            rs.getInt("id_produto"),
                            rs.getString("nome"),
                            rs.getString("categoria"),
                            rs.getDouble("preco_venda"),
                            rs.getInt("quantidade_estoque")
                    );
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao buscar produto: " + e.getMessage());
        }

        return null;
    }

    // EDITAR PRODUTO
    public boolean editar(Produto produto) {

        String sql = "UPDATE produtos SET nome = ?, categoria = ?, "
                + "preco_venda = ?, quantidade_estoque = ? "
                + "WHERE id_produto = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setDouble(3, produto.getPrecoVenda());
            stmt.setInt(4, produto.getQuantidadeEstoque());
            stmt.setInt(5, produto.getIdProduto());

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                JOptionPane.showMessageDialog(null,
                        "Produto atualizado com sucesso!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null,
                        "Produto não encontrado!");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao editar produto: " + e.getMessage());
        }

        return false;
    }

    // EXCLUIR PRODUTO
    public boolean excluir(int idProduto) {

        String sql = "DELETE FROM produtos WHERE id_produto = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProduto);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                JOptionPane.showMessageDialog(null,
                        "Produto excluído com sucesso!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null,
                        "Produto não encontrado!");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao excluir produto: " + e.getMessage());
        }

        return false;
    }
}
