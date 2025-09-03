package org.model;

public class Carro {
    public String marca;
    protected String modelo;
    int ano;
    private double preco;

    public Carro() {
        this.marca = "volkswagen";
        this.modelo = "jetta";
        this.ano = 2021;
        this.preco = 100.000;
    }

    public void exibirDetalhes() {
        System.out.println("Marca " + marca);
        System.out.println("Modelo " + modelo);
        System.out.println("Ano " + ano);
        System.out.println("Preco " + preco);
    }

}
