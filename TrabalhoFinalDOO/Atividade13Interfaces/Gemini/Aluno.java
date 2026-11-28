package TrabalhoFinalDOO.Atividade13Interfaces.Gemini;

import java.util.ArrayList;

public class Aluno {
    private String nome;
    private ArrayList<Double> notas;

    public Aluno(String nome) {
        this.nome = nome;
        this.notas = new ArrayList<>();
    }

    public void adicionarNota(double nota) {
        if (nota >= 0.0 && nota <= 10.0) {
            this.notas.add(nota);
        }
    }

    public double calcularMedia() {
        if (this.notas.isEmpty()) {
            return 0.0;
        }
        double soma = 0.0;
        for (double nota : this.notas) {
            soma += nota;
        }
        return soma / this.notas.size();
    }

    public double identificarMaiorNota() {
        if (this.notas.isEmpty()) {
            return 0.0;
        }
        double maior = this.notas.get(0);
        for (double nota : this.notas) {
            if (nota > maior) {
                maior = nota;
            }
        }
        return maior;
    }

    public double identificarMenorNota() {
        if (this.notas.isEmpty()) {
            return 0.0;
        }
        double menor = this.notas.get(0);
        for (double nota : this.notas) {
            if (nota < menor) {
                menor = nota;
            }
        }
        return menor;
    }

    public boolean verificarAprovacao() {
        return calcularMedia() >= 6.0;
    }

    public void exibirBoletim() {
        System.out.println("=== Boletim do Aluno: " + this.nome + " ===");
        System.out.println("Notas: " + this.notas);
        System.out.printf("Maior Nota: %.2f%n", identificarMaiorNota());
        System.out.printf("Menor Nota: %.2f%n", identificarMenorNota());
        System.out.printf("Média Final: %.2f%n", calcularMedia());
        System.out.println("Situação: " + (verificarAprovacao() ? "Aprovado" : "Reprovado"));
        System.out.println("----------------------------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Double> getNotas() {
        return notas;
    }
}