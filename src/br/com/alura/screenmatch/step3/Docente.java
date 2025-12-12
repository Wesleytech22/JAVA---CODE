package br.com.alura.screenmatch.step3;

public class Docente extends Aluno implements NotasAno {
    private String nomeProfessor;
    private String materia;

    public Docente (String nomeAluno, int idade, String nomeProfessor, String materia){
        super(nomeAluno, idade);
        this.nomeProfessor = nomeProfessor;
        this.materia = materia;
    }

    // Getters e Setters de Docente (mantidos)
    public void setMateria(String materia){
        this.materia = materia;
    }

    public void setNomeProfessor(String nomeProfessor){
        this.nomeProfessor = nomeProfessor;
    }

    public String getNomeProfessor(){
        return nomeProfessor;
    }

    public String getMateria(){
        return materia;
    }

    @Override
    public double calcularMedia(double nota1, double nota2) {
        System.out.println("Docente não calcula média de notas.");
        return 0.0;
    }

    @Override
    public void notas(Double notas) {
        if (notas > 10.0 || notas < 0.0) {
            System.out.println("Erro: Nota fora da faixa válida (0 a 10).");
        } else if (notas < 5.0) {
            System.out.println("Resultado: Reprovado. Infelizmente você não atingiu a nota mínima.");
        } else if (notas >= 5.0 && notas < 6.0) {
            System.out.println("Resultado: Nota de recuperação. Precisa melhorar!");
        } else if (notas >= 6.0 && notas < 8.0) {
            System.out.println("Resultado: Aprovado. Boa nota, Parabéns!");
        } else { // Notas de 8.0 a 10.0
            System.out.println("Resultado: Aprovado. Excelente nota, Parabéns!");
        }
    }
}