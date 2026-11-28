package TrabalhoFinalDOO.Atividade27ClassesAbstratas.ChatGPT;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Personagem> personagens = new ArrayList<>();

        personagens.add(new Guerreiro("Arthur", 150, 10, 30, "Espada"));
        personagens.add(new Mago("Merlin", 90, 12, 45, "Bola de Fogo"));
        personagens.add(new Guerreiro("Thor", 180, 15, 40, "Martelo"));
        personagens.add(new Mago("Luna", 100, 8, 35, "Raio de Gelo"));

        System.out.println("=== PERSONAGENS DO JOGO ===");

        for (Personagem personagem : personagens) {
            personagem.apresentarInformacoes();
            System.out.println("-------------------------");
        }

        System.out.println("\n=== ATAQUES ===");

        for (Personagem personagem : personagens) {
            personagem.atacar();
        }

        System.out.println("\n=== RECEBENDO DANO ===");

        personagens.get(0).receberDano(50);
        personagens.get(1).receberDano(30);

        System.out.println("\n=== VIDA ATUAL ===");

        for (Personagem personagem : personagens) {
            System.out.println(personagem.nome + ": "
                    + personagem.consultarVida() + " de vida");
        }
    }
}