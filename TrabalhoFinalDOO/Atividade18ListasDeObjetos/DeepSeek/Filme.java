package TrabalhoFinalDOO.Atividade18ListasDeObjetos.DeepSeek;

// Arquivo: Filme.java

public class Filme {
    private String titulo;
    private String diretor;
    private int anoDeLancamento;
    private int duracaoEmMinutos;

    public Filme(String titulo, String diretor, int anoDeLancamento, int duracaoEmMinutos) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.anoDeLancamento = anoDeLancamento;
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Diretor: " + diretor);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println("Duração em minutos: " + duracaoEmMinutos);
        System.out.println();
    }
}