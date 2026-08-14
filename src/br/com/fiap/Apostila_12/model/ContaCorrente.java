package br.com.fiap.Apostila_12.model;

public class ContaCorrente {

    private double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor) throws Exception{
        if(valor <= 0)
            throw new Exception("Valor Inválido para depósito");
        this.saldo += valor;
    }
}
