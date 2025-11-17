package br.com.infnet.ex05;

public class ClienteRegras {
    private static final int IDADE_SENIOR = 61;
    private static final int RENDA_SENIOR_PREMIUM = 5001;
    private static final int RENDA_JOVEM_PREMIUM = 7001;
    private static final int NUM_COMPRAS_SENIOR_PREMIUM = 11;
    private static final int NUM_COMPRAS_JOVEM_PREMIUM = 21;

    public boolean clientePremiumSenior(int idade, double renda, int compras){
        return idade >= IDADE_SENIOR && renda >= RENDA_SENIOR_PREMIUM && compras >= NUM_COMPRAS_SENIOR_PREMIUM;
    }

    public boolean clienteRegularSenior(int idade, double renda, int compras){
        return idade >= IDADE_SENIOR && renda >= RENDA_SENIOR_PREMIUM && compras < NUM_COMPRAS_SENIOR_PREMIUM;
    }

    public boolean clienteSeniorBaixaRenda(int idade, double renda){
        return idade >= IDADE_SENIOR && renda < RENDA_SENIOR_PREMIUM;
    }

    public boolean clientePremiumJovem(int idade, double renda, int compras){
        return idade < IDADE_SENIOR && renda >= RENDA_JOVEM_PREMIUM && compras >= NUM_COMPRAS_JOVEM_PREMIUM;
    }

    public boolean clienteRegularJovem(int idade, double renda, int compras){
        return idade < IDADE_SENIOR && renda >= RENDA_JOVEM_PREMIUM && compras < NUM_COMPRAS_JOVEM_PREMIUM;
    }

    public boolean clienteJovemBaixaRenda(int idade, double renda){
        return idade < IDADE_SENIOR && renda < RENDA_JOVEM_PREMIUM;
    }
}
