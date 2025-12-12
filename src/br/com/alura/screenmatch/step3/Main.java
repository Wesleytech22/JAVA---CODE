package br.com.alura.screenmatch.step3;

// Renomeado para EscolaApp (convenção)
public class Main {
    public static void main(String[] args) {
        Docente professor = new Docente(
                "Maria Oliveira", 40,
                "Maria Oliveira", "História"
        );

        AlunoRegular aluno1 = new AlunoRegular("João Silva", 17);

        double notaFinal = 7.5; // Nota que o docente irá atribuir

        // 3. O Docente atribui a nota ao Aluno
        aluno1.setNota(notaFinal);

        System.out.println("------------------------------------");
        System.out.println("📝 Docente " + professor.getNomeProfessor() + " avaliando o Aluno...");
        System.out.println("------------------------------------");

        // Exibindo dados do aluno
        System.out.print("Aluno avaliado: ");
        aluno1.exibirDados();
        System.out.println("\n");

        System.out.println("⭐ Avaliação do Desempenho (Nota: " + aluno1.getNota() + "):");
        professor.notas(aluno1.getNota());

        // Testando o método abstrato herdado de Aluno (só funciona em AlunoRegular)
        System.out.println("\n--- Testando o método Abstrato: ---");
        aluno1.calcularMedia(7.5, 8.5);
        System.out.println("------------------------------------\n");

        AlunoRegular aluno2 = new AlunoRegular("Pedro Mendes", 16);
        double notaReprovacao = 4.0;
        aluno2.setNota(notaReprovacao);

        System.out.println("--- Avaliação do Aluno Pedro Mendes ---");
        System.out.print("Aluno avaliado: ");
        aluno2.exibirDados();
        System.out.println("⭐ Avaliação do Desempenho (Nota: " + aluno2.getNota() + "):");
        professor.notas(aluno2.getNota());
    }
}