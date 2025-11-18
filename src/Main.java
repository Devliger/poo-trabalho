import model.Residuo;
import threads.GeradorResiduo;
import threads.Coletor;
import service.Estatisticas;
import service.RelatorioAmbiental;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Classe principal que orquestra a simulação de coleta seletiva.
 * 
 * Funcionalidades:
 * - Cria 5 threads geradoras de resíduos
 * - Cria 1 thread coletora
 * - Executa a simulação por 3 minutos (180000ms)
 * - Gera relatório final com estatísticas e análise ambiental
 */
public class Main {
    private static final int NUM_GERADORES = 5;
    private static final long TEMPO_SIMULACAO_MS = 180000; // 3 minutos

    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("           SIMULADOR DE COLETA SELETIVA - INICIANDO");
        System.out.println("=".repeat(80));
        System.out.println("Tempo de simulação: " + (TEMPO_SIMULACAO_MS / 1000) + " segundos (" + 
                         (TEMPO_SIMULACAO_MS / 60000) + " minutos)");
        System.out.println("Número de geradores: " + NUM_GERADORES);
        System.out.println("=".repeat(80) + "\n");

        // Fila sincronizada para armazenar resíduos
        ConcurrentLinkedQueue<Residuo> filaResiduos = new ConcurrentLinkedQueue<>();

        // Listas para armazenar resíduos coletados
        List<Residuo> reciclaveis = new ArrayList<>();
        List<Residuo> naoReciclaveis = new ArrayList<>();

        // Cria e inicia os geradores
        GeradorResiduo[] geradores = new GeradorResiduo[NUM_GERADORES];
        for (int i = 0; i < NUM_GERADORES; i++) {
            geradores[i] = new GeradorResiduo(i + 1, filaResiduos);
            geradores[i].start();
        }

        // Cria e inicia o coletor
        Coletor coletor = new Coletor(filaResiduos, reciclaveis, naoReciclaveis);
        coletor.start();

        // Aguarda o tempo de simulação
        try {
            System.out.println("\n⏱️  Simulação em andamento...\n");
            Thread.sleep(TEMPO_SIMULACAO_MS);
        } catch (InterruptedException e) {
            System.err.println("Erro ao aguardar tempo de simulação: " + e.getMessage());
        }

        // Encerra as threads
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                    ENCERRANDO SIMULAÇÃO");
        System.out.println("=".repeat(80) + "\n");

        // Para todos os geradores
        for (GeradorResiduo gerador : geradores) {
            gerador.parar();
        }

        // Para o coletor
        coletor.parar();

        // Aguarda todas as threads terminarem
        try {
            for (GeradorResiduo gerador : geradores) {
                gerador.join();
            }
            coletor.join();
        } catch (InterruptedException e) {
            System.err.println("Erro ao aguardar finalização das threads: " + e.getMessage());
        }

        // Gera estatísticas e relatório
        Estatisticas estatisticas = new Estatisticas(
            reciclaveis, 
            naoReciclaveis, 
            geradores,
            coletor.getTempoTotalColeta()
        );

        RelatorioAmbiental relatorio = new RelatorioAmbiental(estatisticas);
        relatorio.gerarRelatorio();
    }
}

