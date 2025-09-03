package org.model;

public class Aluno {
    public Object exibirInformacoes;
    protected String nome;
    private int idade;
    public String matricula;
    String curso;

    public Aluno() {
        this.nome = "Danillo";
        this.idade = 20;
        this.matricula = "0000";
        this.curso = "Eng.Software";
    }

    public Aluno(String nome, int idade, String matricula, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.curso = curso;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: " + curso);
    }
}
