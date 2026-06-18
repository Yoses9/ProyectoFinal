
package modelo;
import java.util.ArrayList;
import java.util.List;

public class AgenciaViajes {
    private List<PaqueteTuristico> paquetes;

    public AgenciaViajes() {
        paquetes = new ArrayList<>();
    }

    // metodo para agregar paquetes
    public void agregarPaquete(PaqueteTuristico paquete) {
        paquetes.add(paquete);
    }

    // metodo para listar los paquetes 
    public List<PaqueteTuristico> obtenerPaquetes() {
        return paquetes;
    }
}