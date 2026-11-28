package TrabalhoFinalDOO.Atividade15TratamentoDeExceções.Gemini;

public class ProdutoInvalidoException extends Exception {
    public ProdutoInvalidoException(String mensagem) {
        super(mensagem);
    }
}