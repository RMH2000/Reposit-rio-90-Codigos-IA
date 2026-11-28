package TrabalhoFinalDOO.Atividade11SobrecargaDeMétodos.Gemini;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Notificavel> notificacoes = new ArrayList<>();

        Notificavel email1 = new NotificacaoEmail("Confirmação de Matrícula");
        Notificavel sms1 = new NotificacaoSMS("Vivo");
        Notificavel email2 = new NotificacaoEmail("Aviso de Manutenção");
        Notificavel sms2 = new NotificacaoSMS("Claro");

        notificacoes.add(email1);
        notificacoes.add(sms1);
        notificacoes.add(email2);
        notificacoes.add(sms2);

        for (int i = 0; i < notificacoes.size(); i++) {
            Notificavel notificacao = notificacoes.get(i);
            if (notificacao instanceof NotificacaoEmail) {
                notificacao.enviarNotificacao("aluno@universidade.edu.br", "Sua solicitação foi processada com sucesso.");
            } else {
                notificacao.enviarNotificacao("(31) 99999-8888", "Código de verificação: 4829.");
            }
        }
    }
}