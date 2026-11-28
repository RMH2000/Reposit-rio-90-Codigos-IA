package TrabalhoFinalDOO.Atividade27ClassesAbstratas.Gemini;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Personagem> personagens = new ArrayList<>();

        Guerreiro guerreiro1 = new Guerreiro("Arthur", 150, 3, 25, "Espada Longa");
        Mago mago1 = new Mago("Merlin", 100, 4, 40, 30);
        Guerreiro guerreiro2 = new Guerreiro("Lancelot", 140, 2, 20, "Machado de Guerra");
        Mago mago2 = new Mago("Morgana", 110, 3, 10, 28);

        personagens.add(guerreiro1);
        personagens.add(mago1);
        personagens.add(guerreiro2);
        personagens.add(mago2);

        Personagem alvoChefe = new Guerreiro("Dragão Ancião", 300, 10, 45, "Garras");

        System.out.println("=== Status Inicial ===");
        for (Personagem p : personagens) {
            p.exibirStatus();
        }
        alvoChefe.exibirStatus();
        System.out.println("--------------------------------------------------");

        System.out.println("=== Rodada de Ataques contra " + alvoChefe.getNome() + " ===");
        for (Personagem atacante : personagens) {
            atacante.atacar(alvoChefe);
        }
        System.out.println("--------------------------------------------------");

        System.out.println("Vida restante de " + alvoChefe.getNome() + ": " + alvoChefe.consultarQuantidadeVida());
        System.out.println("--------------------------------------------------");

        alvoChefe.atacar(mago1);
        System.out.println("Vida restante de " + mago1.getNome() + ": " + mago1.consultarQuantidadeVida());
    }
}