package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.ChatGPT;

public class NotificacaoSMS implements Notificavel {
    private String telefone;
    private String mensagem;

    public NotificacaoSMS(String telefone, String mensagem) {
        this.telefone = telefone;
        this.mensagem = mensagem;
    }

    @Override
    public void enviarNotificacao() {
        System.out.println("Enviando SMS para: " + telefone);
        System.out.println("Mensagem: " + mensagem);
        System.out.println("-------------------------");
    }
}