package br.com.alura.screenmatch;

public class main {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("Wesley",9000.0);
        funcionario1.setCargo("Gerente de Projetos");
        System.out.println("Nome do funcionario: " + funcionario1.getNome() );
        System.out.println("Cargo do funcionario: " + funcionario1.getCargo() );
        System.out.println("Salario do funcionario: " + funcionario1.getSalario() );

//        Funcionario funcionario2 = new Funcionario("Guilherme", 8500.0);
//        funcionario2.setCargo("Desenvolvedor");



        funcionario1.reajustarSalario(5.0);
        funcionario1.reajustarSalario(10.0);
        funcionario1.exibirInformacoes();
    }

}
