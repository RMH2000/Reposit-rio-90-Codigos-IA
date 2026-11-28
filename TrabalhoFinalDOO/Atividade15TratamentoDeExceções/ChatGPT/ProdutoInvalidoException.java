package TrabalhoFinalDOO.Atividade15TratamentoDeExceções.ChatGPT;

public class ProdutoInvalidoException extends Exception {

    public ProdutoInvalidoException(String mensagem) {
        super(mensagem);
    }
}