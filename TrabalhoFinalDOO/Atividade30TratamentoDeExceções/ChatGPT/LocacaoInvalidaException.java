package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.ChatGPT;

public class LocacaoInvalidaException extends Exception {
    public LocacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}