package TrabalhoFinalDOO.Atividade27ClassesAbstratas.DeepSeek;

// Arquivo: Main.java

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Guerreiro guerreiro1 = new Guerreiro("Thor", 120, 5, "Machado", 30);
        Guerreiro guerreiro2 = new Guerreiro("Achilles", 100, 4, "Espada", 25);
        Mago mago1 = new Mago("Merlin", 80, 6, "Fogo", 40);
        Mago mago2 = new Mago("Gandalf", 90, 7, "Gelo", 45);

        ArrayList<Personagem> personagens = new ArrayList<Personagem>();
        personagens.add(guerreiro1);
        personagens.add(guerreiro2);
        personagens.add(mago1);
        personagens.add(mago2);

        System.out.println("=== Informações dos personagens ===");

        for (int i = 0; i < personagens.size(); i++) {
            personagens.get(i).exibirInformacoes();
        }

        System.out.println("=== Ataques com polimorfismo ===");

        for (int i = 0; i < personagens.size(); i++) {
            personagens.get(i).atacar();
        }

        System.out.println();

        System.out.println("=== Personagens recebendo dano ===");
        guerreiro1.receberDano(50);
        mago1.receberDano(30);
        guerreiro2.receberDano(100);
        System.out.println();

        System.out.println("=== Estado após receber dano ===");

        for (int i = 0; i < personagens.size(); i++) {
            Personagem personagemAtual = personagens.get(i);
            System.out.println(personagemAtual.getNome()
                    + " - Vida: " + personagemAtual.consultarQuantidadeDeVida()
                    + " - Está vivo? " + personagemAtual.estaVivo());
        }

        System.out.println();

        System.out.println("=== Nova rodada de ataques ===");

        for (int i = 0; i < personagens.size(); i++) {
            personagens.get(i).atacar();
        }
    }
}