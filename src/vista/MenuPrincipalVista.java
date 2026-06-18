
package vista;
import modelo.AgenciaViajes;
import javax.swing.*;
import java.awt.*;

public class MenuPrincipalVista extends BaseFrame {
    public MenuPrincipalVista(AgenciaViajes sistema) {
        super(sistema, "Agencia de Viajes - Menú Principal");
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setLayout(new FlowLayout());

        JButton btnRegistrar = new JButton("Registrar Nuevo Paquete");
        
        // la logica de navegacion 
        btnRegistrar.addActionListener(e -> {
            cambiarVista(new FormularioPaqueteVista(sistema));
        });

        add(btnRegistrar);
    }
}