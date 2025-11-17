package br.com.infnet.ex07;

public class RelatorioJson implements  RelatorioFactory {
    @Override
    public void gerarCabecalho() {
        System.out.println("Cabecalho do JSON");
    }

    @Override
    public void gerarCorpo() {
        System.out.println("Corpo do JSON");
    }

    @Override
    public void gerarRodape() {
        System.out.println("Rodape do JSON");
    }
}
