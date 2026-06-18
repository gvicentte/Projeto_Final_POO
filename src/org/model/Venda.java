package org.model;

import java.util.*;

public class Venda {
    private int id;
    private Cliente cliente;
    private List<ItemVenda> itens = new ArrayList<>();

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<ItemVenda> getItens() { return itens; }

    public double getTotal() {
        double total = 0;
        for (ItemVenda i : itens) {
            total += i.getSubtotal();
        }
        return total;
    }
}