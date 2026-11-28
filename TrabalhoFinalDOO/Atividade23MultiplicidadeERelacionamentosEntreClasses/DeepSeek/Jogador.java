package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.DeepSeek;

// Arquivo: Jogador.java

public class Jogador {
    private String nome;
    private int idade;
    private String posicaoEmCampo;

    public Jogador(String nome, int idade, String posicaoEmCampo) {
        this.nome = nome;
        this.idade = idade;
        this.posicaoEmCampo = posicaoEmCampo;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getPosicaoEmCampo() {
        return posicaoEmCampo;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Posição em campo: " + posicaoEmCampo);
        System.out.println();
    }
}