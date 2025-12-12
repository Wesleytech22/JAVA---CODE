package br.com.alura.screenmatch.step3;

public abstract class Aluno { // AGORA É ABSTRATA
    protected String nome;
    protected int idade;
    private double nota;

    public Aluno (String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome(){
        return nome;
    }

    public int getIdade(){
        return idade;
    }

    public double getNota() {
        return nota;
    }

    public void setNome (String nome){
        this.nome = nome;
    }

    public  void setIdade (int idade){
        this.idade = idade;
    }

    public void setNota (double nota){
        this.nota = nota;
    }

    public void exibirDados(){
        System.out.printf("Nome: %s - Idade: %d - Nota: %.2f%n", nome, idade, nota);
    }

    public abstract double calcularMedia(double nota1, double nota2);
}