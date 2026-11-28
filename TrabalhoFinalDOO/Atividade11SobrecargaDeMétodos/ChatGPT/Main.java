package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.ChatGPT;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Notificavel> notificacoes = new ArrayList<>();

        notificacoes.add(new NotificacaoEmail(
                "usuario@email.com",
                "Seu cadastro foi realizado com sucesso."
        ));

        notificacoes.add(new NotificacaoSMS(
                "(33) 99999-9999",
                "Seu código de confirmação é 123456."
        ));

        notificacoes.add(new NotificacaoEmail(
                "cliente@email.com",
                "Seu pedido foi enviado."
        ));

        notificacoes.add(new NotificacaoSMS(
                "(33) 98888-8888",
                "Seu pagamento foi aprovado."
        ));

        System.out.println("=== SISTEMA DE NOTIFICAÇÕES ===");

        for (Notificavel notificacao : notificacoes) {
            notificacao.enviarNotificacao();
        }
    }
}