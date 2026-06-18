
package vista;
import modelo.AgenciaViajes;
import javax.swing.JFrame;

public class BaseFrame extends JFrame {
    protected AgenciaViajes sistema;

    public BaseFrame(AgenciaViajes sistema, String titulo) {
        this.sistema = sistema;
        setTitle(titulo);
        setSize(500, 400); // tamaño para la vista 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // lo centramos 
    }

   
    protected void cambiarVista(BaseFrame nuevaVista) {
        this.dispose(); // cierra la ventana actual
        nuevaVista.setVisible(true); // abre la nueva
    }
}