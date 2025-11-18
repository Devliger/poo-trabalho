package threads;

import model.Residuo;
import model.TipoResiduo;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Thread que gera resíduos aleatórios e os adiciona à fila de coleta.
 * Cada gerador produz resíduos em intervalos aleatórios entre 300-800ms.
 */
public class GeradorResiduo extends Thread {
    private int idGerador;
    private ConcurrentLinkedQueue<Residuo> filaResiduos;
    private volatile boolean rodando;
    private Random random;
    private int quantidadeGerada;

    /**
     * Construtor do gerador de resíduos.
     * 
     * @param idGerador ID único do gerador
     * @param filaResiduos Fila sincronizada onde os resíduos serão adicionados
     */
    public GeradorResiduo(int idGerador, ConcurrentLinkedQueue<Residuo> filaResiduos) {
        this.idGerador = idGerador;
        this.filaResiduos = filaResiduos;
        this.rodando = true;
        this.random = new Random();
        this.quantidadeGerada = 0;
        this.setName("Gerador-" + idGerador);
    }

    @Override
    public void run() {
        System.out.println("[" + getName() + "] Iniciado");
        
        while (rodando) {
            try {
                // Gera um resíduo aleatório
                TipoResiduo[] tipos = TipoResiduo.values();
                TipoResiduo tipoAleatorio = tipos[random.nextInt(tipos.length)];
                
                Residuo residuo = new Residuo(tipoAleatorio, idGerador);
                filaResiduos.offer(residuo);
                quantidadeGerada++;
                
                System.out.println("[" + getName() + "] Gerou: " + tipoAleatorio + " (Total: " + quantidadeGerada + ")");
                
                // Aguarda um tempo aleatório entre 300-800ms
                int tempoEspera = 300 + random.nextInt(500); // 300 a 800ms
                Thread.sleep(tempoEspera);
                
            } catch (InterruptedException e) {
                System.out.println("[" + getName() + "] Interrompido");
                rodando = false;
                break;
            }
        }
        
        System.out.println("[" + getName() + "] Finalizado. Total gerado: " + quantidadeGerada);
    }

    /**
     * Para a execução do gerador.
     */
    public void parar() {
        this.rodando = false;
        this.interrupt();
    }

    /**
     * Retorna a quantidade de resíduos gerados por este gerador.
     * 
     * @return quantidade de resíduos gerados
     */
    public int getQuantidadeGerada() {
        return quantidadeGerada;
    }

    public int getIdGerador() {
        return idGerador;
    }
}

