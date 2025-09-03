package org.principal;

import org.model.*;

public class Main {
    public static void main(String[] args) {

        //Carro carro1 = new Carro();
        //carro1.exibirDetalhes();

        //Livro livro1 = new Livro();
        //livro1.detalhesDoLivro();

        //Aluno aluno1 = new Aluno();
        //aluno1.exibirInformacoes();

        Cliente cliente1 = new Cliente();
        ContaBancaria conta1 = new ContaBancaria();

        System.out.println("=== Cliente 1 ===");
        cliente1.exibirDadosCliente();
        conta1.exibirSaldo();

        System.out.println("\n=== Cliente 2 ===");
        // Criando cliente e conta com construtor com parâmetros
        Cliente cliente2 = new Cliente("João Silva", "123.456.789-00");
        ContaBancaria conta2 = new ContaBancaria("98765-4", 2500.75);

        cliente2.exibirDadosCliente();
        conta2.exibirSaldo();
    }
}
