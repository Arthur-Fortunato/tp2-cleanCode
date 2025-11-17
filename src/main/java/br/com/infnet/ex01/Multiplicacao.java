package br.com.infnet.ex01;

public class Multiplicacao {
    public static int multiplicarResultadoPorDois(int num1, int num2) {
        int resultado = num1 + num2;
        return resultado * 2;
    }
}

/*
Mudei o nome da classe de "A" para "Multiplicacao"
porque representa melhor o que a classe está fazendo(poderia ter colocado OperacaoMatematica também).

Mudei o nome da função para identificar o que aquela função deve fazer, mudei as letras "x" e "z" para "num1" e "num2" para identificar
o que deve ser recebido como parâmetro, mudei de int z para int resultado porque ajuda a identificar melhor o que o código retorna
depois da operação matemática
 */