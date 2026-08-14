package br.com.fiap.Apostila_12.view;

import br.com.fiap.Apostila_12.exception.SenhaInvalidaException;
import br.com.fiap.Apostila_12.model.Login;

import java.util.Scanner;

public class Exemplo3 {
    static void main() {
        Scanner leitor = new Scanner(System.in);

        //pedir o usuario e senha
            System.out.println("digite o seu Usuario: ");
            String usuario = leitor.next();

            System.out.println("digite a sua senha");
            String senha = leitor.next();

            try {
                //criar o login
                Login login = new Login(usuario, senha);

                //exibir uma mensagem de sucesso
                System.out.println("usuario registrado" + login.getUsuario());
            } catch (SenhaInvalidaException e) {
                System.out.println(e.getMessage());
            } finally {
                leitor.close();
            }

    }

}
