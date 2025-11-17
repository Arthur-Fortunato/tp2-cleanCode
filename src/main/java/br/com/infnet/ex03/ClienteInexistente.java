package br.com.infnet.ex03;

public class ClienteInexistente implements Cliente {
    @Override
    public String getNome() {
        return "O cliente não existe";
    }
}
