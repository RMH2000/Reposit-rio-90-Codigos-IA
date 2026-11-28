package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.Gemini;

public class NotificacaoEmail implements Notificavel {
    private String assunto;

    public NotificacaoEmail(String assunto) {
        this.assunto = assunto;
    }

    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        System.out.println("=== Enviando E-mail ===");
        System.out.println("Para: " + destinatario);
        System.out.println("Assunto: " + this.assunto);
        System.out.println("Mensagem: " + mensagem);
        System.out.println("--------------------------------");
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }
}