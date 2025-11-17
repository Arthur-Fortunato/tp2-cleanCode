package br.com.infnet.ex02;

public class Desconto {
    public double calcular(double preco) {
        double desconto = 0.9;
        int valorMinimo = 1000;
        if  (preco >= valorMinimo) {
            return preco * desconto;
        }
        return preco;
    }
}

/*
mudei o operador ternário para um if simples e resolvi o problema de só dar desconto para valores acima de 1000
trocando o sinal de "> por ">=", substituí os valores soltos e criei variáveis locais para
melhorar o entendimento do que o número representa
 */
