package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.ChatGPT;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Competicao {
    private String nome;
    private ArrayList<Competidor> competidores;

    public Competicao(String nome) {
        this.nome = nome;
        this.competidores = new ArrayList<>();
    }

    public void cadastrarCompetidor(Competidor competidor) {
        for (Competidor existente : competidores) {
            if (existente.getNumeroIdentificacao() == competidor.getNumeroIdentificacao()) {
                System.out.println("Já existe um competidor com esse número de identificação.");
                return;
            }
        }

        competidores.add(competidor);
        System.out.println("Competidor cadastrado com sucesso.");
    }

    public Competidor buscarCompetidor(int numeroIdentificacao) {
        for (Competidor competidor : competidores) {
            if (competidor.getNumeroIdentificacao() == numeroIdentificacao) {
                return competidor;
            }
        }

        return null;
    }

    public Competidor identificarMaiorPontuacao() {
        if (competidores.isEmpty()) {
            return null;
        }

        Competidor maior = competidores.get(0);

        for (Competidor competidor : competidores) {
            if (competidor.getPontuacao() > maior.getPontuacao()) {
                maior = competidor;
            }
        }

        return maior;
    }

    public Competidor identificarMenorPontuacao() {
        if (competidores.isEmpty()) {
            return null;
        }

        Competidor menor = competidores.get(0);

        for (Competidor competidor : competidores) {
            if (competidor.getPontuacao() < menor.getPontuacao()) {
                menor = competidor;
            }
        }

        return menor;
    }

    public double calcularMediaPontuacoes() {
        if (competidores.isEmpty()) {
            return 0;
        }

        double soma = 0;

        for (Competidor competidor : competidores) {
            soma += competidor.getPontuacao();
        }

        return soma / competidores.size();
    }

    public void ordenarCompetidores() {
        Collections.sort(competidores, new Comparator<Competidor>() {
            @Override
            public int compare(Competidor c1, Competidor c2) {
                return Double.compare(c2.getPontuacao(), c1.getPontuacao());
            }
        });
    }

    public void exibirClassificacaoFinal() {
        if (competidores.isEmpty()) {
            System.out.println("Não há competidores cadastrados.");
            return;
        }

        ordenarCompetidores();

        System.out.println("\n=== CLASSIFICAÇÃO FINAL: " + nome + " ===");

        for (int i = 0; i < competidores.size(); i++) {
            Competidor competidor = competidores.get(i);

            System.out.println((i + 1) + "º lugar");
            competidor.apresentarInformacoes();
            System.out.println("-------------------------");
        }
    }
}