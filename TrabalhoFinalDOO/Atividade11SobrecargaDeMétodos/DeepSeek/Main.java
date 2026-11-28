package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.DeepSeek;

// Arquivo: Main.java

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Notificavel> notificacoes = new ArrayList<Notificavel>();

        notificacoes.add(new NotificacaoEmail("ana@exemplo.com"));
        notificacoes.add(new NotificacaoSMS("(11) 91234-5678"));
        notificacoes.add(new NotificacaoEmail("bruno@exemplo.com"));
        notificacoes.add(new NotificacaoSMS("(21) 99876-5432"));

        String mensagem = "Sua matrícula foi confirmada com sucesso.";

        System.out.println("=== Enviando notificações ===");
        System.out.println();

        for (int i = 0; i < notificacoes.size(); i++) {
            Notificavel notificavel = notificacoes.get(i);
            notificavel.enviarNotificacao(mensagem);
        }
    }
}