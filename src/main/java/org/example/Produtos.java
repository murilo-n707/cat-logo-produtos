package org.example;


public class Produtos {
    String nome;
    double valor;
    String categoria;

    public Produtos(String nome, double valor, String categoria) {
        this.nome = nome;
        this.valor = valor;
        this.categoria = categoria;
        }
    @Override
    public String toString() {
        return "Produto: " + nome + " | Preço: R$ " + valor + " | Categoria: " + categoria;
    }
}

