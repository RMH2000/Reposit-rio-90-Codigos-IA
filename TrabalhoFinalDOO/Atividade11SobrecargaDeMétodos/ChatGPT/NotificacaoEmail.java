package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.ChatGPT;

public class NotificacaoEmail implements Notificavel {
    private String destinatario;
    private String mensagem;

    public NotificacaoEmail(String destinatario, String mensagem) {
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    @Override
    public void enviarNotificacao() {
        System.out.println("Enviando e-mail para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
        System.out.println("-------------------------");
    }
}