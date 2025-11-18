package br.com.infnet.ex09;

import java.util.LinkedList;
import java.util.Queue;

public class FilaMensagens {
    private final Queue<Object> mensagens = new LinkedList<>();

    public Object verProximaMensagem() {
        return mensagens.peek();
    }

    public Object consumirMensagem() {
        return mensagens.poll();
    }
}

/*
da forma anterior existia um problema que ele pegava a próxima mensagem e excluía a mensagem anterior, consultar uma mensagem
não deveria fazer ela sumir. Criei dois métodos, um para visualizar a próxima mensagem sem alterar nada "verProximaMensagem"(usando o peek())
e um para "consumirMensagem"(esse sim remove a mensagem), ou seja, separei a leitura e a remoção da mensagem
*/