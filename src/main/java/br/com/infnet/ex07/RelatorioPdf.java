package br.com.infnet.ex07;

public class RelatorioPdf implements RelatorioFactory{
    @Override
    public void gerarCabecalho() {
        System.out.println("Cabecalho do pdf");
    }
    @Override
    public void gerarCorpo() {
        System.out.println("Corpo do pdf");
    }
    @Override
    public void gerarRodape() {
        System.out.println("Rodape do pdf");
    }
}
