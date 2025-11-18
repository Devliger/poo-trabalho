package threads;

import model.Residuo;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Thread coletora que remove resíduos da fila e os separa em recicláveis e não recicláveis.
 * Processa a fila de forma sincronizada.
 */
public class Coletor extends Thread {
    private ConcurrentLinkedQueue<Residuo> filaResiduos;
    private List<Residuo> reciclaveis;
    private List<Residuo> naoReciclaveis;
    private volatile boolean rodando;
    private long tempoInicio;
    private int quantidadeColetada;

    /**
     * Construtor do coletor.
     * 
     * @param filaResiduos Fila sincronizada de onde os resíduos serão coletados
     * @param reciclaveis Lista onde serão armazenados os resíduos recicláveis
     * @param naoReciclaveis Lista onde serão armazenados os resíduos não recicláveis
     */
    public Coletor(ConcurrentLinkedQueue<Residuo> filaResiduos, 
                   List<Residuo> reciclaveis, 
                   List<Residuo> naoReciclaveis) {
        this.filaResiduos = filaResiduos;
        this.reciclaveis = reciclaveis;
        this.naoReciclaveis = naoReciclaveis;
        this.rodando = true;
        this.tempoInicio = System.currentTimeMillis();
        this.quantidadeColetada = 0;
        this.setName("Coletor");
    }

    @Override
    public void run() {
        System.out.println("[" + getName() + "] Iniciado");
        
        while (rodando) {
            try {
                // Remove resíduo da fila de forma sincronizada
                Residuo residuo = filaResiduos.poll();
                
                if (residuo != null) {
                    // Separa em recicláveis ou não recicláveis
                    synchronized (reciclaveis) {
                        synchronized (naoReciclaveis) {
                            if (residuo.isReciclavel()) {
                                reciclaveis.add(residuo);
                                System.out.println("[" + getName() + "] Coletou RECICLÁVEL: " + residuo.getTipo());
                            } else {
                                naoReciclaveis.add(residuo);
                                System.out.println("[" + getName() + "] Coletou NÃO RECICLÁVEL: " + residuo.getTipo());
                            }
                        }
                    }
                    quantidadeColetada++;
                } else {
                    // Se a fila estiver vazia, aguarda um pouco antes de tentar novamente
                    Thread.sleep(50);
                }
                
            } catch (InterruptedException e) {
                System.out.println("[" + getName() + "] Interrompido");
                rodando = false;
                break;
            }
        }
        
        // Coleta os resíduos restantes na fila
        processarResiduosRestantes();
        
        long tempoTotal = System.currentTimeMillis() - tempoInicio;
        System.out.println("[" + getName() + "] Finalizado. Total coletado: " + quantidadeColetada + 
                         " | Tempo total: " + (tempoTotal / 1000.0) + "s");
    }

    /**
     * Processa os resíduos que ainda estão na fila após o encerramento.
     */
    private void processarResiduosRestantes() {
        Residuo residuo;
        while ((residuo = filaResiduos.poll()) != null) {
            synchronized (reciclaveis) {
                synchronized (naoReciclaveis) {
                    if (residuo.isReciclavel()) {
                        reciclaveis.add(residuo);
                    } else {
                        naoReciclaveis.add(residuo);
                    }
                }
            }
            quantidadeColetada++;
        }
    }

    /**
     * Para a execução do coletor.
     */
    public void parar() {
        this.rodando = false;
        this.interrupt();
    }

    /**
     * Retorna a quantidade total de resíduos coletados.
     * 
     * @return quantidade coletada
     */
    public int getQuantidadeColetada() {
        return quantidadeColetada;
    }

    /**
     * Retorna o tempo total de coleta em milissegundos.
     * 
     * @return tempo total de coleta
     */
    public long getTempoTotalColeta() {
        return System.currentTimeMillis() - tempoInicio;
    }
}

