package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.DeepSeek;

// Arquivo: Computador.java

import java.util.ArrayList;

public class Computador {
    private String nome;
    // Composição: os componentes fazem parte do computador.
    // Ao remover o computador, seus componentes deixam de existir como parte dele.
    private ArrayList<Componente> componentes;

    public Computador(String nome) {
        this.nome = nome;
        this.componentes = new ArrayList<Componente>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarComponente(Componente componente) {
        if (componente == null) {
            System.out.println("Componente inválido.");
            return;
        }

        componentes.add(componente);
        System.out.println("Componente \"" + componente.getNome()
                + "\" adicionado ao computador " + nome + ".");
    }

    public boolean removerComponente(String nomeDoComponente) {
        for (int i = 0; i < componentes.size(); i++) {
            Componente componenteAtual = componentes.get(i);

            if (componenteAtual.getNome().equals(nomeDoComponente)) {
                componentes.remove(i);
                System.out.println("Componente \"" + nomeDoComponente
                        + "\" removido do computador " + nome + ".");
                return true;
            }
        }

        System.out.println("Componente \"" + nomeDoComponente
                + "\" não encontrado no computador " + nome + ".");
        return false;
    }

    public void listarComponentes() {
        System.out.println("=== Componentes do computador " + nome + " ===");

        if (componentes.isEmpty()) {
            System.out.println("Nenhum componente instalado.");
            System.out.println();
            return;
        }

        for (int i = 0; i < componentes.size(); i++) {
            System.out.println("Componente " + (i + 1) + ":");
            componentes.get(i).exibirInformacoes();
        }
    }

    public double calcularValorTotal() {
        double total = 0;

        for (int i = 0; i < componentes.size(); i++) {
            total = total + componentes.get(i).getPreco();
        }

        return total;
    }

    public void exibirResumo() {
        System.out.println("Computador: " + nome);
        System.out.println("Quantidade de componentes: " + componentes.size());
        System.out.println("Valor total dos componentes: R$ "
                + String.format("%.2f", calcularValorTotal()));
        System.out.println();
    }
}