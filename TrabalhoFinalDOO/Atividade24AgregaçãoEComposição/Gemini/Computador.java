package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.Gemini;

import java.util.ArrayList;

public class Computador {
    private String identificacao;
    private ArrayList<Componente> componentes;

    public Computador(String identificacao) {
        this.identificacao = identificacao;
        this.componentes = new ArrayList<>();
    }

    public void adicionarComponente(String nome, String modelo, double preco, Fabricante fabricante) {
        Componente novoComponente = new Componente(nome, modelo, preco, fabricante);
        this.componentes.add(novoComponente);
    }

    public boolean removerComponentePorNome(String nome) {
        for (int i = 0; i < this.componentes.size(); i++) {
            if (this.componentes.get(i).getNome().equalsIgnoreCase(nome)) {
                this.componentes.remove(i);
                return true;
            }
        }
        return false;
    }

    public void listarComponentesInstalados() {
        System.out.println("=== Componentes Instalados - " + this.identificacao + " ===");
        if (this.componentes.isEmpty()) {
            System.out.println("Nenhum componente instalado.");
        } else {
            for (Componente componente : this.componentes) {
                componente.exibirInformacoes();
            }
        }
        System.out.printf("Valor Total dos Componentes: R$ %.2f%n", calcularValorTotal());
        System.out.println("--------------------------------------------------");
    }

    public double calcularValorTotal() {
        double total = 0.0;
        for (Componente componente : this.componentes) {
            total += componente.getPreco();
        }
        return total;
    }

    public String getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(String identificacao) {
        this.identificacao = identificacao;
    }

    public ArrayList<Componente> getComponentes() {
        return componentes;
    }
}