package TrabalhoFinalDOO.Atividade01ClassesObjetosAtributosEMetodos.Gemini;

public class Musica {
    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private boolean curtida;

    public Musica(String titulo, String artista, int duracaoSegundos) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracaoSegundos = duracaoSegundos;
        this.curtida = false;
    }

    public void curtir() {
        this.curtida = true;
    }

    public void descurtir() {
        this.curtida = false;
    }

    public void exibirInformacoes() {
        String statusCurtida = this.curtida ? "Sim" : "Não";
        System.out.println("Título: " + this.titulo);
        System.out.println("Artista: " + this.artista);
        System.out.println("Duração: " + this.duracaoSegundos + " segundos");
        System.out.println("Curtida: " + statusCurtida);
        System.out.println("-----------------------------");
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public int getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        this.duracaoSegundos = duracaoSegundos;
    }

    public boolean isCurtida() {
        return curtida;
    }
}
