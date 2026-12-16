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

/**
 * Classe DAO responsável pelas operações CRUD da entidade Produto
 * no banco de dados MySQL.
 */
public class ProdutoDAO {

    /**
     * Cadastra um novo produto no banco de dados (CREATE).
     * O id_produto é gerado automaticamente pelo AUTO_INCREMENT do MySQL.
     */
    public boolean salvar(Produto produto) {
        String sql = "INSERT INTO produtos (nome, categoria, preco_venda, quantidade_estoque) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setDouble(3, produto.getPrecoVenda());
            stmt.setInt(4, produto.getQuantidadeEstoque());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null,
                        "Produto cadastrado com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
            return false;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar o produto no banco de dados:\n" + e.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        } finally {
            fecharRecursos(conn, stmt, null);
        }
    }

    /**
     * Lista todos os produtos cadastrados (READ - Consulta geral).
     */
    public List<Produto> listarTodos() {
        String sql = "SELECT id_produto, nome, categoria, preco_venda, quantidade_estoque FROM produtos ORDER BY id_produto ASC";
        List<Produto> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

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
                    "Erro ao listar os produtos:\n" + e.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            fecharRecursos(conn, stmt, rs);
        }

        return lista;
    }

    /**
     * Pesquisa produtos pelo nome (ou parte do nome) usando LIKE (READ - Pesquisa).
     */
    public List<Produto> pesquisarPorNome(String termoPesquisa) {
        String sql = "SELECT id_produto, nome, categoria, preco_venda, quantidade_estoque "
                   + "FROM produtos WHERE nome LIKE ? ORDER BY nome ASC";
        List<Produto> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + termoPesquisa + "%");
            rs = stmt.executeQuery();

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
                    "Erro ao pesquisar produtos:\n" + e.getMessage(),
                    "Erro de Pesquisa",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            fecharRecursos(conn, stmt, rs);
        }

        return lista;
    }

    /**
     * Busca um único produto pelo seu ID (útil para carregar dados antes da edição).
     */
    public Produto buscarPorId(int idProduto) {
        String sql = "SELECT id_produto, nome, categoria, preco_venda, quantidade_estoque "
                   + "FROM produtos WHERE id_produto = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Produto produto = null;

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idProduto);
            rs = stmt.executeQuery();

            if (rs.next()) {
                produto = new Produto(
                        rs.getInt("id_produto"),
                        rs.getString("nome"),
                        rs.getString("categoria"),
                        rs.getDouble("preco_venda"),
                        rs.getInt("quantidade_estoque")
                );
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao buscar produto por ID:\n" + e.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            fecharRecursos(conn, stmt, rs);
        }

        return produto;
    }

    /**
     * Atualiza os dados de um produto existente no banco de dados (UPDATE).
     */
    public boolean editar(Produto produto) {
        String sql = "UPDATE produtos SET nome = ?, categoria = ?, preco_venda = ?, quantidade_estoque = ? "
                   + "WHERE id_produto = ?";
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setDouble(3, produto.getPrecoVenda());
            stmt.setInt(4, produto.getQuantidadeEstoque());
            stmt.setInt(5, produto.getIdProduto());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null,
                        "Produto atualizado com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                return true;
            } else {
                JOptionPane.showMessageDialog(null,
                        "Nenhum produto encontrado com o ID informado.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
                return false;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao atualizar o produto:\n" + e.getMessage(),
                    "Erro de Atualização",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        } finally {
            fecharRecursos(conn, stmt, null);
        }
    }

    /**
     * Exclui um produto do banco de dados pelo seu ID (DELETE).
     */
    public boolean excluir(int idProduto) {
        String sql = "DELETE FROM produtos WHERE id_produto = ?";
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idProduto);

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null,
                        "Produto excluído com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                return true;
            } else {
                JOptionPane.showMessageDialog(null,
                        "Produto não encontrado para exclusão.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
                return false;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao excluir o produto:\n" + e.getMessage(),
                    "Erro de Exclusão",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        } finally {
            fecharRecursos(conn, stmt, null);
        }
    }

    /**
     * Método auxiliar chamado nos blocos finally para fechar ResultSet,
     * PreparedStatement e Connection com segurança.
     */
    private void fecharRecursos(Connection conn, PreparedStatement stmt, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            System.err.println("Erro ao fechar ResultSet: " + e.getMessage());
        }

        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (SQLException e) {
            System.err.println("Erro ao fechar PreparedStatement: " + e.getMessage());
        }

        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("Erro ao fechar Connection: " + e.getMessage());
        }
    }
}
