package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.DeepSeek;

// Arquivo: NotificacaoEmail.java

public class NotificacaoEmail implements Notificavel {
    private String destinatario;

    public NotificacaoEmail(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getDestinatario() {
        return destinatario;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("=== E-mail ===");
        System.out.println("Para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
        System.out.println();
    }
}