package com.example.demo.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="tbl-order")
public class order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String nome;
    private double preco;

    @OneToMany
    List<pedido> pedidoList;

    public order(){}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<pedido> getPedidoList() {
        return pedidoList;
    }

    public void setPedidoList(List<pedido> pedidoList) {
        this.pedidoList = pedidoList;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
