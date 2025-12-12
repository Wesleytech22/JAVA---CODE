package br.com.alura.screenmatch.step3;

// classe concreta que estende a classe abstrata Aluno
public class AlunoRegular extends Aluno {

    public AlunoRegular(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public double calcularMedia(double nota1, double nota2) {
        double media = (nota1 + nota2) / 2.0;
        System.out.printf("Média de %s: %.2f%n", getNome(), media);
        return media;
    }
}