package TrabalhoFinalDOO.Atividade19EncapsulamentoEValidaçãoDeAtributos.Gemini;

public class Produto {
    private String nome;
    private double preco;
    private String codigoIdentificacao;

    public Produto(String nome, double preco, String codigoIdentificacao) {
        setNome(nome);
        setPreco(preco);
        this.codigoIdentificacao = codigoIdentificacao;
    }

    public boolean aplicarDesconto(double percentualDesconto) {
        if (percentualDesconto > 0 && percentualDesconto <= 100) {
            double valorDesconto = this.preco * (percentualDesconto / 100.0);
            double novoPreco = this.preco - valorDesconto;
            if (novoPreco > 0) {
                this.preco = novoPreco;
                return true;
            }
        }
        return false;
    }

    public void exibirInformacoes() {
        System.out.println("Código: " + this.codigoIdentificacao);
        System.out.println("Produto: " + this.nome);
        System.out.printf("Preço: R$ %.2f%n", this.preco);
        System.out.println("--------------------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Erro: O nome do produto não pode ser vazio.");
            if (this.nome == null) {
                this.nome = "Produto Sem Nome";
            }
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Erro: O preço deve ser maior que zero.");
            if (this.preco <= 0) {
                this.preco = 1.0;
            }
        }
    }

    public String getCodigoIdentificacao() {
        return codigoIdentificacao;
    }
}