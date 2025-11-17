package br.com.infnet.ex07;

public class RelatorioService {
    public void gerarRelatorio(String tipo) {
        RelatorioFactory factory = getFactory(tipo);
        if (factory == null) {
            throw new IllegalArgumentException("O tipo de relatório deve ser PDF, CSV ou JSON.");
        }
        factory.gerarCabecalho();
        factory.gerarCorpo();
        factory.gerarRodape();
    }

    private RelatorioFactory getFactory(String tipo){
        return switch (tipo.toUpperCase()) {
            case "PDF"  -> new RelatorioPdf();
            case "CSV"  -> new RelatorioCsv();
            case "JSON" -> new RelatorioJson();
            default     -> null;
        };
    }
}

/*
o código do enunciado tem vários IFs aninhados, como dito anteriormente isso é uma prática ruim, ela dificulta a manutenção do código,
no código anterior existiam funções que poderiam ter sido trocadas por uma interface com o nome das funções,
fazendo com que o código pudesse ser reutilizado facilmente.
Do jeito que eu fiz, cada relatório tem a própria classe que gera o cabeçalho, o corpo e o rodapé, além de um switch responsável por
selecionar qual relatório eu desejo

 */
