package br.com.fiap.Apostila_12.view;

import br.com.fiap.Apostila_12.model.ContaCorrente;

import java.util.Scanner;

public class Exemplo4 {

    static void main() {
        ContaCorrente cc = new ContaCorrente();
        Scanner leitor = new Scanner(System.in);
        try {
            System.out.println("quanto deseja depositar em sua conta: ");
            double deposito = leitor.nextDouble();
            cc.depositar(deposito);
            System.out.println("saldo final: " + cc.getSaldo());

        } catch (Exception e){
            System.out.println(e.getMessage());
        } finally {
            leitor.close();
        }

    }
}
