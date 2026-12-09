
package models;

public class Produto {

    private int idProduto;
    private String nome;
    private String categoria;
    private double precoVenda;
    private int quantidadeEstoque;

    public Produto(int idProduto, String nome,
            String categoria, double precoVenda,
            int quantidadeEstoque) {

        this.idProduto = idProduto;
        this.nome = nome;
        this.categoria = categoria;
        this.precoVenda = precoVenda;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
}
