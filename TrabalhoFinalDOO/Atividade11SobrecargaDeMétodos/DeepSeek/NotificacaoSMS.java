package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.DeepSeek;

// Arquivo: NotificacaoSMS.java

public class NotificacaoSMS implements Notificavel {
    private String numeroTelefone;

    public NotificacaoSMS(String numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }

    public String getNumeroTelefone() {
        return numeroTelefone;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("=== SMS ===");
        System.out.println("Para: " + numeroTelefone);
        System.out.println("Mensagem: " + mensagem);
        System.out.println();
    }
}