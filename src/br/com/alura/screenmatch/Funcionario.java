package br.com.alura.screenmatch;

public abstract class Funcionario {
    protected String nome;
    private String cargo;
    protected Double salario;
    private int controleReajuste;

    public Funcionario(String nome, Double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public String getNome() {
        return nome;
    }

    public Double getSalario() {
        return salario;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void exibirInformacoes() {
        System.out.printf("salario de %s é %.2f %n", nome, salario);
    }

    public void reajustarSalario(double percentual) {
        if (controleReajuste >= 1) {
            System.out.println("Não é possível realizar mais de 1 reajuste");
        } else {
            controleReajuste++;
            salario += salario * (percentual / 100);
            System.out.printf("Novo salario de %s é %.2f %n", nome, salario);
        }
    }

    public void reajustarSalario(){
        salario += 500;
        System.out.printf("\nSalario com dissidio da %s é %.2f %n", nome, salario);
    }

    public abstract void calcularPLR();
}
