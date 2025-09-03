package org.model;

public class ContaBancaria {
    public String numeroConta;
    private double saldo;

    public ContaBancaria() {
        this.numeroConta = "0000";
        this.saldo = 0.0;
    }

    public ContaBancaria(String numeroConta, double saldo) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void exibirSaldo() {
        System.out.println("Número da Conta: " + numeroConta);
        System.out.println("Saldo: R$ " + saldo);
    }
}
