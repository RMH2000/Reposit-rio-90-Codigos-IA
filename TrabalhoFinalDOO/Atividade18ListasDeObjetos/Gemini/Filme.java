package TrabalhoFinalDOO.Atividade18ListasDeObjetos.Gemini;

public class Filme {
    private String titulo;
    private String diretor;
    private int anoLancamento;
    private int duracaoEmMinutos;

    public Filme(String titulo, String diretor, int anoLancamento, int duracaoEmMinutos) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.anoLancamento = anoLancamento;
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + this.titulo);
        System.out.println("Diretor: " + this.diretor);
        System.out.println("Ano de Lançamento: " + this.anoLancamento);
        System.out.println("Duração: " + this.duracaoEmMinutos + " minutos");
        System.out.println("--------------------------------");
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }
}