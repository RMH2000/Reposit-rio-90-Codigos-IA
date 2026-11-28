package TrabalhoFinalDOO.Atividade21Herança.Gemini;

public class Elefante extends Animal {
    private double comprimentoTrombaMetros;

    public Elefante(String nome, int idade, double comprimentoTrombaMetros) {
        super(nome, idade, "Loxodonta africana (Elefante)");
        this.comprimentoTrombaMetros = comprimentoTrombaMetros;
    }

    public void borrifarAgua() {
        System.out.println(this.nome + " usou sua tromba de " + this.comprimentoTrombaMetros + "m para borrifar água e se refrescar.");
    }

    @Override
    public void emitirSom() {
        System.out.println(this.nome + " brame: PRUUUUUU!");
    }

    @Override
    public void apresentarInformacoes() {
        System.out.println("=== Ficha do Elefante ===");
        super.apresentarInformacoes();
        System.out.printf("Comprimento da Tromba: %.2f metros%n", this.comprimentoTrombaMetros);
        System.out.println("--------------------------------");
    }

    public double getComprimentoTrombaMetros() {
        return comprimentoTrombaMetros;
    }

    public void setComprimentoTrombaMetros(double comprimentoTrombaMetros) {
        this.comprimentoTrombaMetros = comprimentoTrombaMetros;
    }
}