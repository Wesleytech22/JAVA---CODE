package br.com.alura.screenmatch;

public class main {
    public static void main(String[] args) {

//        Gerente gerente = new Gerente("Wesley",5000.0);
//        gerente.reajustarSalario(5);
//        gerente.setBonus(500.0);
//        gerente.exibirInformacoes();

        Funcionario gerente = new Gerente("Wesley", 15000.0);
        ((Gerente) gerente).envioProjeto("");
        gerente.exibirInformacoes();

        Funcionario desenvolvedor = new Desenvolvedor("Wesley", 17000.0, "Fullstack");
        desenvolvedor.exibirInformacoes();
        desenvolvedor.reajustarSalario();
        desenvolvedor.exibirInformacoes();








//        Funcionario functionary1 = new Funcionario("Wesley",9000.0);
//        funcionario1.setCargo("Gerente de Projetos");
//        System.out.println("Nome do funcionario: " + funcionario1.getNome() );
//        System.out.println("Cargo do funcionario: " + funcionario1.getCargo() );
//        System.out.println("Salario do funcionario: " + funcionario1.getSalario() );
//
////        Funcionario funcionario2 = new Funcionario("Guilherme", 8500.0);
////        funcionario2.setCargo("Desenvolvedor");
//
//
//
//        funcionario1.reajustarSalario(5.0);
//        funcionario1.reajustarSalario(10.0);
//        funcionario1.exibirInformacoes();
    }

}
