package br.com.alura.screenmatch;

public class Desenvolvedor extends Funcionario{
    private String stack;

    public Desenvolvedor(String nome, Double salario, String stack){
        super(nome,salario);
        this.stack = stack;
    }

    public String getStack(){
        return stack;

    }

    @Override
    public void exibirInformacoes() {
        System.out.printf("Nome do desenvolvedor: %s - Salário: %.2f - Stack de especialização: %s",
                nome,salario,stack);
    }

    @Override
    public void calcularPLR() {
        System.out.println("PLR do Desenvolvedor:");
    }
}
