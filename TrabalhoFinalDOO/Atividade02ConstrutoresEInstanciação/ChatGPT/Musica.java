package TrabalhoFinalDOO.Atividade02ConstrutoresEInstanciação.ChatGPT;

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

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Duração: " + duracao + " segundos");
        System.out.println("Duração em minutos: " + duracaoEmMinutos());
        System.out.println("Curtida: " + (curtida ? "Sim" : "Não"));
        System.out.println("-------------------------");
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