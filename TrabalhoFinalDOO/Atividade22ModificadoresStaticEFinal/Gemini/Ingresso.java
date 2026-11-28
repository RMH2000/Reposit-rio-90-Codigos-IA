package TrabalhoFinalDOO.Atividade22ModificadoresStaticEFinal.Gemini;

public class Ingresso {
    private static int proximoId = 1;
    private static int quantidadeEmitida = 0;

    private final int identificador;
    private String evento;
    private String setor;
    private double preco;

    public Ingresso(String evento, String setor, double preco) {
        this.identificador = proximoId;
        proximoId++;
        quantidadeEmitida++;

        this.evento = evento;
        this.setor = setor;
        this.preco = preco;
    }

    public static int consultarQuantidadeEmitida() {
        return quantidadeEmitida;
    }

    public void exibirInformacoes() {
        System.out.println("Ingresso ID #" + this.identificador);
        System.out.println("Evento: " + this.evento);
        System.out.println("Setor: " + this.setor);
        System.out.printf("Preço: R$ %.2f%n", this.preco);
        System.out.println("--------------------------------");
    }

    public int getIdentificador() {
        return identificador;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}