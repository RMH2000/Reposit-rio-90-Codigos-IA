package TrabalhoFinalDOO.Atividade03ListasDeObjetos.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica("Aquarela", "Toquinho", 240);
        Musica musica2 = new Musica("Garota de Ipanema", "Tom Jobim", 180);
        Musica musica3 = new Musica("Anunciação", "Alceu Valença", 220);
        Musica musica4 = new Musica("Construção", "Chico Buarque", 380);

        Playlist playlist = new Playlist("Minhas Favoritas");

        System.out.println("=== Adicionando músicas ===");
        playlist.adicionarMusica(musica1);
        playlist.adicionarMusica(musica2);
        playlist.adicionarMusica(musica3);
        System.out.println();

        System.out.println("=== Quantidade de músicas ===");
        System.out.println("Total: " + playlist.quantidadeDeMusicas());
        System.out.println();

        System.out.println("=== Consultando música pela posição 1 ===");
        Musica consultada = playlist.consultarMusica(1);

        if (consultada != null) {
            consultada.exibirInformacoes();
        }

        System.out.println("=== Verificando se músicas pertencem à playlist ===");
        System.out.println("A música \"" + musica1.getTitulo() + "\" pertence? " + playlist.pertence(musica1));
        System.out.println("A música \"" + musica4.getTitulo() + "\" pertence? " + playlist.pertence(musica4));
        System.out.println();

        System.out.println("=== Removendo a música 2 ===");
        playlist.removerMusica(musica2);
        System.out.println();

        System.out.println("=== Quantidade após remoção ===");
        System.out.println("Total: " + playlist.quantidadeDeMusicas());
        System.out.println();

        System.out.println("=== Estado final da playlist ===");
        playlist.exibirPlaylist();
    }
}