package br.com.fiap.Apostila_12.model;

public class Turma {

    private int sala;
    private int qntAlunos;
    private String materia;

    public void alterarSala(int sala){
        if (sala >= 100 && sala <= 1010){
            this.sala = sala;
        } else {
            throw new RuntimeException("sala invalida");
        }
    }

    public int getSala() {
        return sala;
    }

    public int getQntAlunos() {
        return qntAlunos;
    }

    public void setQntAlunos(int qntAlunos) {
        this.qntAlunos = qntAlunos;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }
}
