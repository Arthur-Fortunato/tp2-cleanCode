package br.com.infnet.ex05;

public class ClienteClassificador {
    public String classificarCliente(int idade, double renda, int compras) {
    ClienteRegras cliente = new ClienteRegras();

    if(cliente.clientePremiumSenior(idade, renda, compras)){
        return "Cliente Premium Senior";
    }
    if(cliente.clienteRegularSenior(idade, renda, compras)){
        return "Cliente Regular Senior";
    }
    if(cliente.clienteSeniorBaixaRenda(idade, renda)){
        return "Cliente Senior Baixa Renda";
    }
    if(cliente.clientePremiumJovem(idade, renda, compras)){
        return "Cliente Premium Jovem";
    }
    if (cliente.clienteRegularJovem(idade, renda, compras)){
        return "Cliente Regular Jovem";
    }
    if (cliente.clienteJovemBaixaRenda(idade, renda)){
        return "Cliente Jovem Baixa Renda";
    }
    return "Cliente não classificável";
    }
}

/*
Da forma feita no enunciado há um grande número de IFs, isso deixa o código menos legível, mais difícil de fazer manutenções
e mais difícil de testar, notei também que a função recebe um parâmetro não utilizado(localização).
As mudanças que eu fiz se resumem em fazer verificações independentes, ao invés de deixar tudo dentro de IFs aninhados eu
separei em funções para identificar cada tipo de cliente separadamente, diminuindo a complexidade, facilitando futuras alterações e
deixando muito mais apto a testes
*/
