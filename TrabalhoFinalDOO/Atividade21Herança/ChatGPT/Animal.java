package TrabalhoFinalDOO.Atividade21Herança.ChatGPT;

public class Animal {
    protected String nome;
    protected int idade;
    protected String especie;

    public Animal(String nome, int idade, String especie) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
    }

    public void apresentarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Espécie: " + especie);
    }

    public void emitirSom() {
        System.out.println("O animal emite um som.");
    }
}