package com.sistema.pedidos.entities;


import java.io.Serializable;
import java.util.Objects;

public class Pedido implements Serializable {
    private String id;
    private String item;
    private int qtd_item;
    private Double preco_item;

    public Pedido() {
    }

    public Pedido(String id, String item, int qtd_item, Double preco_item) {
        this.id = id;
        this.item = item;
        this.qtd_item = qtd_item;
        this.preco_item = preco_item;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getQtd_item() {
        return qtd_item;
    }

    public void setQtd_item(int qtd_item) {
        this.qtd_item = qtd_item;
    }

    public Double getPreco_item() {
        return preco_item;
    }

    public void setPreco_item(Double preco_item) {
        this.preco_item = preco_item;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(id, pedido.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", item='" + item + '\'' +
                ", qtd_item=" + qtd_item +
                ", preco_item=" + preco_item +
                '}';
    }
}
