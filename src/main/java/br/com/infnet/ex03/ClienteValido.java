package br.com.infnet.ex03;

public class ClienteValido implements Cliente {
    private final String nome;

    public ClienteValido(String nome) {
        this.nome = nome;
    }

    @Override
    public String getNome() {
        return nome;
    }
}
