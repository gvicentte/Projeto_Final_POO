package org.model;

public class Produto {
    private int id;
    private String nome;
    private double preco;
    private int estoque;
    private Categoria categoria;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) { this.estoque = estoque; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }


    @Override
    public String toString() {
        return nome; // ou descricao, o que você quiser mostrar
    }

}