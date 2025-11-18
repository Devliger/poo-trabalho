package model;

/**
 * Classe que representa um resíduo coletado.
 * Contém informações sobre o tipo, quando foi gerado e qual gerador o produziu.
 */
public class Residuo {
    private TipoResiduo tipo;
    private long timestamp;
    private int idGerador;
    private static int contadorId = 1;
    private int id;

    /**
     * Construtor do resíduo.
     * 
     * @param tipo Tipo do resíduo
     * @param idGerador ID do gerador que produziu este resíduo
     */
    public Residuo(TipoResiduo tipo, int idGerador) {
        this.tipo = tipo;
        this.timestamp = System.currentTimeMillis();
        this.idGerador = idGerador;
        this.id = contadorId++;
    }

    public TipoResiduo getTipo() {
        return tipo;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public int getIdGerador() {
        return idGerador;
    }

    public int getId() {
        return id;
    }

    /**
     * Verifica se o resíduo é reciclável.
     * 
     * @return true se for reciclável (PAPEL, PLASTICO, VIDRO, METAL), false caso contrário
     */
    public boolean isReciclavel() {
        return tipo == TipoResiduo.PAPEL || 
               tipo == TipoResiduo.PLASTICO || 
               tipo == TipoResiduo.VIDRO || 
               tipo == TipoResiduo.METAL;
    }

    @Override
    public String toString() {
        return "Residuo{id=" + id + ", tipo=" + tipo + ", gerador=" + idGerador + ", timestamp=" + timestamp + "}";
    }
}

