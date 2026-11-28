package TrabalhoFinalDOO.Atividade22ModificadoresStaticEFinal.DeepSeek;

// Arquivo: Ingresso.java

public class Ingresso {
    private static int proximoIdentificador = 1;
    private static int quantidadeEmitidos = 0;

    private String evento;
    private String setor;
    private double preco;
    private final int identificador;

    public Ingresso(String evento, String setor, double preco) {
        this.evento = evento;
        this.setor = setor;
        this.preco = preco;
        this.identificador = proximoIdentificador;
        proximoIdentificador++;
        quantidadeEmitidos++;
    }

    public String getEvento() {
        return evento;
    }

    public String getSetor() {
        return setor;
    }

    public double getPreco() {
        return preco;
    }

    public int getIdentificador() {
        return identificador;
    }

    public static int getQuantidadeEmitidos() {
        return quantidadeEmitidos;
    }

    public void exibirInformacoes() {
        System.out.println("Identificador: " + identificador);
        System.out.println("Evento: " + evento);
        System.out.println("Setor: " + setor);
        System.out.println("Preço: R$ " + String.format("%.2f", preco));
        System.out.println();
    }
}