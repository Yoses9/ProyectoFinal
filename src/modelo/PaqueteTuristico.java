
package modelo;

public class PaqueteTuristico {
    private String destino;
    private String tipoPaquete; // Ej: basico o todo Incluido
    private boolean incluyeVuelo;

    public PaqueteTuristico(String destino, String tipoPaquete, boolean incluyeVuelo) {
        this.destino = destino;
        this.tipoPaquete = tipoPaquete;
        this.incluyeVuelo = incluyeVuelo;
    }

    // getters
    public String getDestino() { return destino; }
    public String getTipoPaquete() { return tipoPaquete; }
    public boolean isIncluyeVuelo() { return incluyeVuelo; }
}