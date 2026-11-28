package TrabalhoFinalDOO.Atividade03ListasDeObjetos.ChatGPT;

public class Musica {
    private String titulo;
    private String artista;
    private int duracao;
    private boolean curtida;

    public Musica(String titulo, String artista, int duracao) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
        this.curtida = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Duração: " + duracao + " segundos");
        System.out.println("Duração em minutos: " + duracaoEmMinutos());
        System.out.println("Curtida: " + (curtida ? "Sim" : "Não"));
    }

    public void curtir() {
        curtida = true;
    }

    public void descurtir() {
        curtida = false;
    }

    public double duracaoEmMinutos() {
        return duracao / 60.0;
    }
}