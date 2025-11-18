package service;

import model.TipoResiduo;
import java.util.Map;

/**
 * Classe responsável por gerar o relatório final da simulação.
 */
public class RelatorioAmbiental {
    private Estatisticas estatisticas;

    /**
     * Construtor do relatório ambiental.
     * 
     * @param estatisticas Estatísticas da simulação
     */
    public RelatorioAmbiental(Estatisticas estatisticas) {
        this.estatisticas = estatisticas;
    }

    /**
     * Gera e exibe o relatório completo da simulação.
     */
    public void gerarRelatorio() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                    RELATÓRIO FINAL DA SIMULAÇÃO");
        System.out.println("=".repeat(80) + "\n");

        // Estatísticas por gerador
        exibirEstatisticasPorGerador();

        // Estatísticas por tipo
        exibirEstatisticasPorTipo();

        // Estatísticas gerais
        exibirEstatisticasGerais();

        // Análise ambiental
        exibirAnaliseAmbiental();

        System.out.println("\n" + "=".repeat(80));
        System.out.println("                          FIM DO RELATÓRIO");
        System.out.println("=".repeat(80) + "\n");
    }

    /**
     * Exibe as estatísticas de resíduos gerados por cada gerador.
     */
    private void exibirEstatisticasPorGerador() {
        System.out.println("📊 ESTATÍSTICAS POR GERADOR:");
        System.out.println("-".repeat(80));
        
        Map<Integer, Integer> quantidadePorGerador = estatisticas.getQuantidadePorGerador();
        for (Map.Entry<Integer, Integer> entry : quantidadePorGerador.entrySet()) {
            System.out.printf("  Gerador %d: %d resíduos gerados%n", entry.getKey(), entry.getValue());
        }
        
        System.out.println();
    }

    /**
     * Exibe as estatísticas de resíduos por tipo.
     */
    private void exibirEstatisticasPorTipo() {
        System.out.println("🗂️  QUANTIDADE POR TIPO DE RESÍDUO:");
        System.out.println("-".repeat(80));
        
        Map<TipoResiduo, Integer> quantidadePorTipo = estatisticas.getQuantidadePorTipo();
        for (Map.Entry<TipoResiduo, Integer> entry : quantidadePorTipo.entrySet()) {
            System.out.printf("  %-20s: %d resíduos%n", entry.getKey(), entry.getValue());
        }
        
        System.out.println();
    }

    /**
     * Exibe as estatísticas gerais da simulação.
     */
    private void exibirEstatisticasGerais() {
        System.out.println("📈 ESTATÍSTICAS GERAIS:");
        System.out.println("-".repeat(80));
        
        int total = estatisticas.getQuantidadeTotal();
        int reciclaveis = estatisticas.getQuantidadeReciclaveis();
        int naoReciclaveis = estatisticas.getQuantidadeNaoReciclaveis();
        long tempoTotal = estatisticas.getTempoTotalColeta();
        
        System.out.printf("  Total de resíduos coletados: %d%n", total);
        System.out.printf("  Resíduos recicláveis: %d (%.2f%%)%n", reciclaveis, estatisticas.getPorcentagemReciclaveis());
        System.out.printf("  Resíduos não recicláveis: %d (%.2f%%)%n", naoReciclaveis, 
                        100.0 - estatisticas.getPorcentagemReciclaveis());
        System.out.printf("  Tempo total de coleta: %.2f segundos%n", tempoTotal / 1000.0);
        
        System.out.println();
    }

    /**
     * Exibe a análise ambiental automática.
     */
    private void exibirAnaliseAmbiental() {
        System.out.println("🌍 ANÁLISE AMBIENTAL:");
        System.out.println("-".repeat(80));
        
        double porcentagemReciclaveis = estatisticas.getPorcentagemReciclaveis();
        
        if (porcentagemReciclaveis > 60.0) {
            System.out.println("  ✅ SIMULAÇÃO SUSTENTÁVEL");
            System.out.printf("     Mais de 60%% dos resíduos são recicláveis (%.2f%%)%n", porcentagemReciclaveis);
        } else {
            System.out.println("  ⚠️  SIMULAÇÃO POUCO SUSTENTÁVEL");
            System.out.printf("     Apenas %.2f%% dos resíduos são recicláveis (abaixo de 60%%)%n", porcentagemReciclaveis);
        }
        
        System.out.println();
    }
}

