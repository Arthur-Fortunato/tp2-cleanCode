package br.com.infnet.ex04;

public class Ajuste {
    public Produto aplicarDesconto(Produto produto) {
        double precoAtual = produto.getPreco();
        double precoFinal = precoAtual - 10;
        return new Produto(precoFinal);
    }
}

/*
O problema do código do enunciado vem da mutação direta do produto, isso faz com que todas as partes do sistema que usam
a mesma instância sofram alterações, isso gera os impactos negativos do enunciado, porque o preço do produto passa a mudar sem nenhum controle.
A solução seria criar um novo Produto com o valor ajustado, assim, o objeto original fica intacto,
isso garante a integridade dos dados e evita esses efeitos colaterais
 */