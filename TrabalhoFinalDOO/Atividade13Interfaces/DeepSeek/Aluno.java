package TrabalhoFinalDOO.Atividade13Interfaces.DeepSeek;

// Arquivo: Aluno.java

import java.util.ArrayList;

public class Aluno {
    private String nome;
    private ArrayList<Double> notas;
    private double mediaMinima;

    public Aluno(String nome, double mediaMinima) {
        this.nome = nome;
        this.notas = new ArrayList<Double>();
        this.mediaMinima = mediaMinima;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarNota(double nota) {
        if (nota < 0 || nota > 10) {
            System.out.println("Nota inválida: " + nota + ". A nota deve estar entre 0 e 10.");
            return;
        }

        notas.add(nota);
        System.out.println("Nota " + nota + " adicionada ao aluno " + nome + ".");
    }

    public double calcularMedia() {
        if (notas.isEmpty()) {
            return 0;
        }

        double soma = 0;

        for (int i = 0; i < notas.size(); i++) {
            soma = soma + notas.get(i);
        }

        return soma / notas.size();
    }

    public double obterMaiorNota() {
        if (notas.isEmpty()) {
            return 0;
        }

        double maior = notas.get(0);

        for (int i = 1; i < notas.size(); i++) {
            if (notas.get(i) > maior) {
                maior = notas.get(i);
            }
        }

        return maior;
    }

    public double obterMenorNota() {
        if (notas.isEmpty()) {
            return 0;
        }

        double menor = notas.get(0);

        for (int i = 1; i < notas.size(); i++) {
            if (notas.get(i) < menor) {
                menor = notas.get(i);
            }
        }

        return menor;
    }

    public boolean estaAprovado() {
        return calcularMedia() >= mediaMinima;
    }

    public void exibirBoletim() {
        System.out.println("Aluno: " + nome);
        System.out.println("Quantidade de notas: " + notas.size());
        System.out.println("Notas: " + notas);

        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota cadastrada.");
            System.out.println();
            return;
        }

        System.out.println("Média: " + calcularMedia());
        System.out.println("Maior nota: " + obterMaiorNota());
        System.out.println("Menor nota: " + obterMenorNota());

        if (estaAprovado()) {
            System.out.println("Situação: APROVADO");
        } else {
            System.out.println("Situação: REPROVADO");
        }

        System.out.println();
    }
}