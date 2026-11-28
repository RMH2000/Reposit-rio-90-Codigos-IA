package TrabalhoFinalDOO.Atividade01ClassesObjetosAtributosEMetodos.DeepSeek;

public class Musica {
    private String titulo;
    private String artista;
    private int duracaoEmSegundos;
    private boolean curtida;

    public Musica(String titulo, String artista, int duracaoEmSegundos) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracaoEmSegundos = duracaoEmSegundos;
        this.curtida = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDuracaoEmSegundos() {
        return duracaoEmSegundos;
    }

    public boolean isCurtida() {
        return curtida;
    }

    public void curtir() {
        curtida = true;
        System.out.println("Música \"" + titulo + "\" curtida.");
    }

    public void descurtir() {
        curtida = false;
        System.out.println("Música \"" + titulo + "\" descurtida.");
    }

    public void exibirInformacoes() {
        String statusCurtida = curtida ? "Sim" : "Não";
        System.out.println("Título: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Duração: " + duracaoEmSegundos + " segundos");
        System.out.println("Curtida: " + statusCurtida);
        System.out.println("---------------------------");
    }
}