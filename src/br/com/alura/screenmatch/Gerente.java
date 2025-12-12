package br.com.alura.screenmatch;

public class Gerente extends Funcionario implements Aprovador{
    double bonus;

    public Gerente(String nome, Double salario) {
        super(nome, salario);
        this.bonus = bonus;
    }

    public void setBonus(double bonus){
        this.bonus = bonus;

        if (bonus >= 1){
            salario += bonus;
            System.out.println("Salario atualizado com o bonus: " + salario);
        }else {
            System.out.println("Consulte o seu gestor sobre o bonus esperado!");
        }

    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public void exibirInformacoes() {
        System.out.printf("Gerente: %s - Salario %.2f - Bonus %.2f", nome, salario, bonus);
    }

    @Override
    public void calcularPLR() {
        System.out.println("PLR do Desenvolvedor:");
    }

    public void notificarStatusAprovacao(Aprovacao status){
        switch (status) {
            case APROVADO:
                System.out.println("Projeto foi aprovado com sucesso.");
                break;
            case NAO_APROVADO:
                System.out.println("Infelizmente o projeto foi negado ao setor responsável. " +
                        "Fique ligado nas novas oportunidades lançadas em nosso site.");
                break;
            default:
                // Pode adicionar um terceiro status no enum para 'EM_ANALISE' se necessário.
                System.out.println("Status de aprovação desconhecido.");
        }
    }

    @Override
    public void envioProjeto(String nomeProjeto) {
        if (nomeProjeto == null || nomeProjeto.trim().isEmpty()) {
            System.out.println("Erro: Não foi possível aprovar. O nome do projeto não pode ser vazio.");
            return;
        }

        if (nomeProjeto.toLowerCase().contains("")) {
            System.out.printf("\nProjeto recebido: %s. Analisando critérios...", nomeProjeto);
            // Chama a notificação usando o Enum
            notificarStatusAprovacao(Aprovacao.APROVADO);
        } else {
            System.out.printf("\nProjeto recebido: %s. Necessita de mais informações.", nomeProjeto);
            notificarStatusAprovacao(Aprovacao.NAO_APROVADO);
        }
    }
}
