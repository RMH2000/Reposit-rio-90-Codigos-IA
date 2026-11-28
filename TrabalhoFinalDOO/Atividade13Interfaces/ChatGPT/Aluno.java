package TrabalhoFinalDOO.Atividade13Interfaces.ChatGPT;

import java.util.ArrayList;

public class Aluno {
    private String nome;
    private ArrayList<Double> notas;

    public Aluno(String nome) {
        this.nome = nome;
        this.notas = new ArrayList<>();
    }

    public void adicionarNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            notas.add(nota);
            System.out.println("Nota adicionada com sucesso.");
        } else {
            System.out.println("Nota inválida. Informe um valor entre 0 e 10.");
        }
    }

    public double calcularMedia() {
        if (notas.isEmpty()) {
            return 0;
        }

        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        return soma / notas.size();
    }

    public double maiorNota() {
        if (notas.isEmpty()) {
            return 0;
        }

        double maior = notas.get(0);

        for (double nota : notas) {
            if (nota > maior) {
                maior = nota;
            }
        }

        return maior;
    }

    public double menorNota() {
        if (notas.isEmpty()) {
            return 0;
        }

        double menor = notas.get(0);

        for (double nota : notas) {
            if (nota < menor) {
                menor = nota;
            }
        }

        return menor;
    }

    public boolean verificarAprovacao() {
        return !notas.isEmpty() && calcularMedia() >= 6;
    }

    public void exibirInformacoes() {
        System.out.println("=== BOLETIM DO ALUNO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Notas: " + notas);

        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota cadastrada.");
            return;
        }

        System.out.printf("Média: %.2f%n", calcularMedia());
        System.out.println("Maior nota: " + maiorNota());
        System.out.println("Menor nota: " + menorNota());

        if (verificarAprovacao()) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }
    }
}