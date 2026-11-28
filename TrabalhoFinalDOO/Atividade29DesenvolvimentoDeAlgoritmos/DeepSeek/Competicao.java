package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.DeepSeek;

// Arquivo: Competicao.java

import java.util.ArrayList;

public class Competicao {
    private String nome;
    private ArrayList<Competidor> competidores;

    public Competicao(String nome) {
        this.nome = nome;
        this.competidores = new ArrayList<Competidor>();
    }

    public String getNome() {
        return nome;
    }

    public void cadastrarCompetidor(Competidor competidor) {
        if (competidor == null) {
            System.out.println("Competidor inválido.");
            return;
        }

        if (buscarCompetidor(competidor.getNumeroDeIdentificacao()) != null) {
            System.out.println("Já existe um competidor com o número de identificação "
                    + competidor.getNumeroDeIdentificacao() + ".");
            return;
        }

        competidores.add(competidor);
        System.out.println("Competidor \"" + competidor.getNome() + "\" cadastrado com sucesso.");
    }

    public Competidor buscarCompetidor(int numeroDeIdentificacao) {
        for (int i = 0; i < competidores.size(); i++) {
            Competidor competidorAtual = competidores.get(i);

            if (competidorAtual.getNumeroDeIdentificacao() == numeroDeIdentificacao) {
                return competidorAtual;
            }
        }

        return null;
    }

    public Competidor obterCompetidorComMaiorPontuacao() {
        if (competidores.isEmpty()) {
            return null;
        }

        Competidor maior = competidores.get(0);

        for (int i = 1; i < competidores.size(); i++) {
            Competidor atual = competidores.get(i);

            if (atual.getPontuacao() > maior.getPontuacao()) {
                maior = atual;
            }
        }

        return maior;
    }

    public Competidor obterCompetidorComMenorPontuacao() {
        if (competidores.isEmpty()) {
            return null;
        }

        Competidor menor = competidores.get(0);

        for (int i = 1; i < competidores.size(); i++) {
            Competidor atual = competidores.get(i);

            if (atual.getPontuacao() < menor.getPontuacao()) {
                menor = atual;
            }
        }

        return menor;
    }

    public double calcularMediaDasPontuacoes() {
        if (competidores.isEmpty()) {
            return 0;
        }

        double soma = 0;

        for (int i = 0; i < competidores.size(); i++) {
            soma = soma + competidores.get(i).getPontuacao();
        }

        return soma / competidores.size();
    }

    public ArrayList<Competidor> obterCompetidoresOrdenadosPorPontuacao() {
        ArrayList<Competidor> ordenados = new ArrayList<Competidor>();

        for (int i = 0; i < competidores.size(); i++) {
            ordenados.add(competidores.get(i));
        }

        // Ordenação manual por seleção (decrescente de pontuação),
        // sem usar bibliotecas externas.
        for (int i = 0; i < ordenados.size() - 1; i++) {
            int indiceMaior = i;

            for (int j = i + 1; j < ordenados.size(); j++) {
                if (ordenados.get(j).getPontuacao() > ordenados.get(indiceMaior).getPontuacao()) {
                    indiceMaior = j;
                }
            }

            Competidor auxiliar = ordenados.get(i);
            ordenados.set(i, ordenados.get(indiceMaior));
            ordenados.set(indiceMaior, auxiliar);
        }

        return ordenados;
    }

    public void exibirClassificacaoFinal() {
        System.out.println("=== Classificação final da competição " + nome + " ===");

        if (competidores.isEmpty()) {
            System.out.println("Nenhum competidor cadastrado.");
            System.out.println();
            return;
        }

        ArrayList<Competidor> ordenados = obterCompetidoresOrdenadosPorPontuacao();

        for (int i = 0; i < ordenados.size(); i++) {
            Competidor atual = ordenados.get(i);
            System.out.println((i + 1) + "º lugar - " + atual.getNome()
                    + " (ID " + atual.getNumeroDeIdentificacao() + ")"
                    + " - Pontuação: " + String.format("%.2f", atual.getPontuacao()));
        }

        System.out.println();
    }

    public int quantidadeDeCompetidores() {
        return competidores.size();
    }
}