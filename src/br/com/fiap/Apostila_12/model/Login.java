package br.com.fiap.Apostila_12.model;

import br.com.fiap.Apostila_12.exception.SenhaInvalidaException;

public class Login {
    private String usuario;
    private String senha;

    public Login(String usuario, String senha){
        this.usuario = this.usuario;
        setSenha(this.senha); // chama o setSenha para utilizar a validação

    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        if (senha == null || senha.length() < 8)
            throw new SenhaInvalidaException("Senha invalida");
        this.senha = senha;
    }
}
