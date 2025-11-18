package service;

import model.Residuo;
import model.TipoResiduo;
import threads.GeradorResiduo;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Classe responsável por calcular e armazenar estatísticas da simulação.
 */
public class Estatisticas {
    private List<Residuo> reciclaveis;
    private List<Residuo> naoReciclaveis;
    private GeradorResiduo[] geradores;
    private long tempoTotalColeta;

    /**
     * Construtor das estatísticas.
     * 
     * @param reciclaveis Lista de resíduos recicláveis
     * @param naoReciclaveis Lista de resíduos não recicláveis
     * @param geradores Array com todos os geradores
     * @param tempoTotalColeta Tempo total de coleta em milissegundos
     */
    public Estatisticas(List<Residuo> reciclaveis, 
                        List<Residuo> naoReciclaveis, 
                        GeradorResiduo[] geradores,
                        long tempoTotalColeta) {
        this.reciclaveis = reciclaveis;
        this.naoReciclaveis = naoReciclaveis;
        this.geradores = geradores;
        this.tempoTotalColeta = tempoTotalColeta;
    }

    /**
     * Retorna a quantidade total de resíduos gerados por cada gerador.
     * 
     * @return Map com ID do gerador como chave e quantidade como valor
     */
    public Map<Integer, Integer> getQuantidadePorGerador() {
        Map<Integer, Integer> quantidadePorGerador = new HashMap<>();
        for (GeradorResiduo gerador : geradores) {
            quantidadePorGerador.put(gerador.getIdGerador(), gerador.getQuantidadeGerada());
        }
        return quantidadePorGerador;
    }

    /**
     * Retorna a quantidade total de resíduos por tipo.
     * 
     * @return Map com tipo de resíduo como chave e quantidade como valor
     */
    public Map<TipoResiduo, Integer> getQuantidadePorTipo() {
        Map<TipoResiduo, Integer> quantidadePorTipo = new HashMap<>();
        
        // Inicializa todos os tipos com zero
        for (TipoResiduo tipo : TipoResiduo.values()) {
            quantidadePorTipo.put(tipo, 0);
        }
        
        // Conta resíduos recicláveis
        synchronized (reciclaveis) {
            for (Residuo residuo : reciclaveis) {
                quantidadePorTipo.put(residuo.getTipo(), 
                    quantidadePorTipo.get(residuo.getTipo()) + 1);
            }
        }
        
        // Conta resíduos não recicláveis
        synchronized (naoReciclaveis) {
            for (Residuo residuo : naoReciclaveis) {
                quantidadePorTipo.put(residuo.getTipo(), 
                    quantidadePorTipo.get(residuo.getTipo()) + 1);
            }
        }
        
        return quantidadePorTipo;
    }

    /**
     * Retorna a quantidade total de resíduos recicláveis.
     * 
     * @return quantidade de recicláveis
     */
    public int getQuantidadeReciclaveis() {
        synchronized (reciclaveis) {
            return reciclaveis.size();
        }
    }

    /**
     * Retorna a quantidade total de resíduos não recicláveis.
     * 
     * @return quantidade de não recicláveis
     */
    public int getQuantidadeNaoReciclaveis() {
        synchronized (naoReciclaveis) {
            return naoReciclaveis.size();
        }
    }

    /**
     * Retorna a quantidade total de resíduos.
     * 
     * @return quantidade total
     */
    public int getQuantidadeTotal() {
        return getQuantidadeReciclaveis() + getQuantidadeNaoReciclaveis();
    }

    /**
     * Retorna o tempo total de coleta em milissegundos.
     * 
     * @return tempo total de coleta
     */
    public long getTempoTotalColeta() {
        return tempoTotalColeta;
    }

    /**
     * Calcula a porcentagem de resíduos recicláveis.
     * 
     * @return porcentagem de recicláveis (0-100)
     */
    public double getPorcentagemReciclaveis() {
        int total = getQuantidadeTotal();
        if (total == 0) {
            return 0.0;
        }
        return (getQuantidadeReciclaveis() * 100.0) / total;
    }
}

