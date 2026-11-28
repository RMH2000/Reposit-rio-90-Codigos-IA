package TrabalhoFinalDOO.Atividade21Herança.DeepSeek;

// Arquivo: Elefante.java

public class Elefante extends Animal {
    private double pesoEmQuilos;

    public Elefante(String nome, int idade, double pesoEmQuilos) {
        super(nome, idade, "Elefante");
        this.pesoEmQuilos = pesoEmQuilos;
    }

    public double getPesoEmQuilos() {
        return pesoEmQuilos;
    }

    @Override
    public void apresentarInformacoes() {
        super.apresentarInformacoes();
        System.out.println("Peso: " + pesoEmQuilos + " kg");
        System.out.println();
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " faz: FUUUUUUM!");
    }

    public void tomarBanhoDeLama() {
        System.out.println(nome + " está tomando banho de lama para se refrescar.");
    }
}