package TrabalhoFinalDOO.Atividade21Herança.Gemini;

public class Leao extends Animal {
    private String corJuba;

    public Leao(String nome, int idade, String corJuba) {
        super(nome, idade, "Panthera leo (Leão)");
        this.corJuba = corJuba;
    }

    public void cacarEmGrupo() {
        System.out.println(this.nome + " está liderando o bando em uma caçada na savana.");
    }

    @Override
    public void emitirSom() {
        System.out.println(this.nome + " ruge: ROOOAAAR!");
    }

    @Override
    public void apresentarInformacoes() {
        System.out.println("=== Ficha do Leão ===");
        super.apresentarInformacoes();
        System.out.println("Cor da Juba: " + this.corJuba);
        System.out.println("--------------------------------");
    }

    public String getCorJuba() {
        return corJuba;
    }

    public void setCorJuba(String corJuba) {
        this.corJuba = corJuba;
    }
}