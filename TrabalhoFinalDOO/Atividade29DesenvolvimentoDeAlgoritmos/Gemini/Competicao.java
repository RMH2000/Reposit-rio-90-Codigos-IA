package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.Gemini;

import java.util.ArrayList;

public class Competicao {
    private String nome;
    private ArrayList<Competidor> competidores;

    public Competicao(String nome) {
        this.nome = nome;
        this.competidores = new ArrayList<>();
    }

    public boolean cadastrarCompetidor(Competidor novoCompetidor) {
        if (novoCompetidor == null) {
            return false;
        }
        if (buscarCompetidorPorId(novoCompetidor.getNumeroIdentificacao()) != null) {
            System.out.println("Erro: Já existe um competidor com o número de identificação " + novoCompetidor.getNumeroIdentificacao() + ".");
            return false;
        }
        this.competidores.add(novoCompetidor);
        return true;
    }

    public Competidor buscarCompetidorPorId(int numeroIdentificacao) {
        for (Competidor competidor : this.competidores) {
            if (competidor.getNumeroIdentificacao() == numeroIdentificacao) {
                return competidor;
            }
        }
        return null;
    }

    public Competidor identificarMaiorPontuacao() {
        if (this.competidores.isEmpty()) {
            return null;
        }
        Competidor maior = this.competidores.get(0);
        for (int i = 1; i < this.competidores.size(); i++) {
            Competidor atual = this.competidores.get(i);
            if (atual.getPontuacao() > maior.getPontuacao()) {
                maior = atual;
            }
        }
        return maior;
    }

    public Competidor identificarMenorPontuacao() {
        if (this.competidores.isEmpty()) {
            return null;
        }
        Competidor menor = this.competidores.get(0);
        for (int i = 1; i < this.competidores.size(); i++) {
            Competidor atual = this.competidores.get(i);
            if (atual.getPontuacao() < menor.getPontuacao()) {
                menor = atual;
            }
        }
        return menor;
    }

    public double calcularMediaPontuacoes() {
        if (this.competidores.isEmpty()) {
            return 0.0;
        }
        double soma = 0.0;
        for (Competidor competidor : this.competidores) {
            soma += competidor.getPontuacao();
        }
        return soma / this.competidores.size();
    }

    public void ordenarPorPontuacaoDecrescente() {
        int n = this.competidores.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (this.competidores.get(j).getPontuacao() < this.competidores.get(j + 1).getPontuacao()) {
                    Competidor temp = this.competidores.get(j);
                    this.competidores.set(j, this.competidores.get(j + 1));
                    this.competidores.set(j + 1, temp);
                }
            }
        }
    }

    public void exibirClassificacaoFinal() {
        ordenarPorPontuacaoDecrescente();
        System.out.println("=== Classificação Final - " + this.nome + " ===");
        if (this.competidores.isEmpty()) {
            System.out.println("Nenhum competidor cadastrado.");
            return;
        }
        for (int i = 0; i < this.competidores.size(); i++) {
            Competidor c = this.competidores.get(i);
            System.out.printf("%dº Lugar -> ID: %d | Nome: %s | Pontuação: %.2f%n",
                    (i + 1), c.getNumeroIdentificacao(), c.getNome(), c.getPontuacao());
        }
        System.out.println("--------------------------------------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Competidor> getCompetidores() {
        return competidores;
    }
}