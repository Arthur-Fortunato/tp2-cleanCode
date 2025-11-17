package br.com.infnet.ex07;

public class RelatorioCsv implements RelatorioFactory{
    @Override
    public void gerarCabecalho() {
        System.out.println("Cabecalho do csv");
    }

    @Override
    public void gerarCorpo() {
        System.out.println("Corpo do csv");
    }

    @Override
    public void gerarRodape() {
        System.out.println("Rodape do csv");
    }
}
