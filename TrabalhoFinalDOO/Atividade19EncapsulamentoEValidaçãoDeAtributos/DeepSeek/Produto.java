package TrabalhoFinalDOO.Atividade19EncapsulamentoEValidaçãoDeAtributos.DeepSeek;

// Arquivo: Produto.java

public class Produto {
    private String nome;
    private double preco;
    private String codigoDeIdentificacao;

    public Produto(String nome, double preco, String codigoDeIdentificacao) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Nome inválido. O produto não foi criado corretamente.");
            this.nome = "Sem nome";
        } else {
            this.nome = nome;
        }

        if (preco <= 0) {
            System.out.println("Preço inválido. O preço foi definido como 1.0.");
            this.preco = 1.0;
        } else {
            this.preco = preco;
        }

        this.codigoDeIdentificacao = codigoDeIdentificacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Não foi possível alterar o nome: nome vazio ou inválido.");
            return;
        }

        this.nome = nome;
        System.out.println("Nome alterado com sucesso.");
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("Não foi possível alterar o preço: o valor deve ser maior que zero.");
            return;
        }

        this.preco = preco;
        System.out.println("Preço alterado com sucesso.");
    }

    public String getCodigoDeIdentificacao() {
        return codigoDeIdentificacao;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual <= 0 || percentual >= 100) {
            System.out.println("Desconto inválido. O percentual deve ser maior que 0 e menor que 100.");
            return;
        }

        double valorDoDesconto = preco * (percentual / 100.0);
        double novoPreco = preco - valorDoDesconto;

        if (novoPreco <= 0) {
            System.out.println("Desconto inválido. O preço resultante deve ser maior que zero.");
            return;
        }

        preco = novoPreco;
        System.out.println("Desconto de " + percentual + "% aplicado com sucesso.");
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + String.format("%.2f", preco));
        System.out.println("Código de identificação: " + codigoDeIdentificacao);
        System.out.println();
    }
}