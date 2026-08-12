package br.com.fiap.Apostila_12.view;
import br.com.fiap.Apostila_12.model.Turma;
import java.util.Scanner;

public class Exemplo2 {
    static void main() {
        //instanciar uma turma
        Scanner leitor = new Scanner(System.in);
        Turma turma = new Turma();
        try {
            //pedir para a sala da turma
            System.out.println("digite uma sala de 100 até 1010: ");
            int sala = leitor.nextInt();

            //adicionar a sala na turma
            turma.alterarSala(sala);

            //Exibir a sala a turma
            System.out.println("sala da turma: " + turma.getSala());
        } catch (Exception e){
            System.out.println("Sala invalida");
        }finally {
            leitor.close();
        }


    }
}
