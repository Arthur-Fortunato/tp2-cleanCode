package br.com.infnet.ex12;

public class NotificacaoService {
    public void enviarNotificacao(TipoNotificacao tipo) {
        switch (tipo) {
            case EMAIL:
                System.out.println("Enviando e-mail...");
                break;
            case SMS:
                System.out.println("Enviando SMS...");
                break;
            case PUSH:
                System.out.println("Enviando notificação push...");
                break;
        }
    }
}

/*
O default escondia possíveis adições de notificação, exemplo, criei uma notificação de WHATSAPP no enum e esqueci de colocar no switch,
vai cair no default toda hora, com a retirada do default quando eu adicionar uma nova notificação ele vai disparar uma mensagem
mostrando que o switch não tá cobrindo todas as possibilidades no enum
*/