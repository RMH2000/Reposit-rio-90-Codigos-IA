package TrabalhoFinalDOO.Atividade03ListasDeObjetos.DeepSeek;

// Arquivo: Musica.java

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

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Duração em segundos: " + duracaoEmSegundos);
        System.out.println("Duração em minutos: " + duracaoEmMinutos());

        if (curtida) {
            System.out.println("Curtida: sim");
        } else {
            System.out.println("Curtida: não");
        }

        System.out.println();
    }

    public void curtir() {
        curtida = true;
    }

    public void descurtir() {
        curtida = false;
    }

    public double duracaoEmMinutos() {
        return duracaoEmSegundos / 60.0;
    }
}
