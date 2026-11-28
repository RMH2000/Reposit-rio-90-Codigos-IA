package TrabalhoFinalDOO.Atividade21Herança.DeepSeek;

// Arquivo: Animal.java

public class Animal {
    protected String nome;
    protected int idade;
    protected String especie;

    public Animal(String nome, int idade, String especie) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEspecie() {
        return especie;
    }

    public void apresentarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Espécie: " + especie);
    }

    public void emitirSom() {
        System.out.println(nome + " emitiu um som genérico.");
    }
}