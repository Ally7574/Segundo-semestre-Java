package br.com.fiap.Apostila_12.view;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exemplo1 {

    static void main(String[] args) {
        //Ler um numero que representa o andar com scanner
        Scanner leitor = new Scanner(System.in);
        try {
            System.out.println("Digite o andar da sala");
            int andar = leitor.nextInt();
            System.out.println("você está no " + andar + "° andar");
        } catch (InputMismatchException e){
            String andar = leitor.next();
            System.out.println("você está no " + andar + " andar");
        } finally {
            leitor.close();
        }


    }

}
