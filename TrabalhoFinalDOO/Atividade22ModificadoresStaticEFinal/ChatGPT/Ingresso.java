package TrabalhoFinalDOO.Atividade22ModificadoresStaticEFinal.ChatGPT;

public class Ingresso {
    private String evento;
    private String setor;
    private double preco;
    private final int identificador;

    private static int proximoIdentificador = 1;
    private static int quantidadeIngressos = 0;

    public Ingresso(String evento, String setor, double preco) {
        this.evento = evento;
        this.setor = setor;
        this.preco = preco;
        this.identificador = proximoIdentificador;

        proximoIdentificador++;
        quantidadeIngressos++;
    }

    public void apresentarInformacoes() {
        System.out.println("Identificador: " + identificador);
        System.out.println("Evento: " + evento);
        System.out.println("Setor: " + setor);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("-------------------------");
    }

    public static int consultarQuantidadeIngressos() {
        return quantidadeIngressos;
    }
}