package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.Gemini;

public class NotificacaoSMS implements Notificavel {
    private String operadora;

    public NotificacaoSMS(String operadora) {
        this.operadora = operadora;
    }

    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        System.out.println("=== Enviando SMS ===");
        System.out.println("Operadora: " + this.operadora);
        System.out.println("Número: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
        System.out.println("--------------------------------");
    }

    public String getOperadora() {
        return operadora;
    }

    public void setOperadora(String operadora) {
        this.operadora = operadora;
    }
}