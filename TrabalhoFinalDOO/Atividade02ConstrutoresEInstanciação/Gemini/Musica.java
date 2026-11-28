package TrabalhoFinalDOO.Atividade02ConstrutoresEInstanciação.Gemini;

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

    public void curtir() {
        this.curtida = true;
    }

    public void descurtir() {
        this.curtida = false;
    }

    public double duracaoEmMinutos() {
        return this.duracaoEmSegundos / 60.0;
    }

    public void exibirInformacoes() {
        String statusCurtida = this.curtida ? "Sim" : "Não";
        System.out.println("Título: " + this.titulo);
        System.out.println("Artista: " + this.artista);
        System.out.println("Duração em segundos: " + this.duracaoEmSegundos + "s");
        System.out.printf("Duração em minutos: %.2f min%n", duracaoEmMinutos());
        System.out.println("Curtida: " + statusCurtida);
        System.out.println("--------------------------------");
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

    public int getDuracaoEmSegundos() {
        return duracaoEmSegundos;
    }

    public void setDuracaoEmSegundos(int duracaoEmSegundos) {
        this.duracaoEmSegundos = duracaoEmSegundos;
    }

    public boolean isCurtida() {
        return curtida;
    }
}