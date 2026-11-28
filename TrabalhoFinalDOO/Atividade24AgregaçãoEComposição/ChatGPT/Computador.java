package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.ChatGPT;

import java.util.ArrayList;

public class Computador {
    private String nome;
    private ArrayList<Componente> componentes;

    public Computador(String nome) {
        this.nome = nome;
        this.componentes = new ArrayList<>();
    }

    public void adicionarComponente(Componente componente) {
        componentes.add(componente);
        System.out.println(componente.getNome() + " adicionado ao computador " + nome + ".");
    }

    public void removerComponente(String nomeComponente) {
        for (Componente componente : componentes) {
            if (componente.getNome().equalsIgnoreCase(nomeComponente)) {
                componentes.remove(componente);
                System.out.println("Componente removido com sucesso.");
                return;
            }
        }

        System.out.println("Componente não encontrado.");
    }

    public void listarComponentes() {
        System.out.println("\n=== COMPONENTES DO COMPUTADOR " + nome + " ===");

        if (componentes.isEmpty()) {
            System.out.println("Nenhum componente instalado.");
            return;
        }

        for (Componente componente : componentes) {
            componente.apresentarInformacoes();
            System.out.println("-------------------------");
        }
    }

    public double calcularValorTotal() {
        double total = 0;

        for (Componente componente : componentes) {
            total += componente.getPreco();
        }

        return total;
    }
}