package org.model;

public class ItemVenda {

    private Produto produto;
    private int quantidade;
    private double precoUnit;

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPrecoUnit() { return precoUnit; }
    public void setPrecoUnit(double precoUnit) { this.precoUnit = precoUnit; }

    public double getSubtotal() {
        return quantidade * precoUnit;
    }
}