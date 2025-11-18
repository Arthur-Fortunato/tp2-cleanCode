package br.com.infnet.ex08;

public class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public boolean podeComprar(double valor) {
        return saldo >= valor;
    }

    public void efetuarCompra(double valor) {
        saldo -= valor;
    }
}

/*
A função "podeComprar" deveria só consultar se a pessoa tem saldo o suficiente para realizar a compra, mas do jeito que foi
feito, ele faz a verificação em conjunto com a mudança do saldo, não era para isso acontecer. Usando o CQS eu separei a função
que verifica se o usuário tem saldo para comprar e a função que faz a mudança no saldo da conta
*/