package vista;
import modelo.AgenciaViajes;
import modelo.PaqueteTuristico;
import javax.swing.*;
import java.awt.*;

public class FormularioPaqueteVista extends BaseFrame {
    private JTextField txtDestino;
    private JComboBox<String> cbTipo;
    private JCheckBox chkVuelo;

    public FormularioPaqueteVista(AgenciaViajes sistema) {
        super(sistema, "Registrar Paquete");
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setLayout(new GridLayout(4, 2, 10, 10));

        
        add(new JLabel("Destino:"));
        txtDestino = new JTextField();
        add(txtDestino);

        add(new JLabel("Tipo de Paquete:"));
        String[] tipos = {"Aventura", "Relax", "Cultural", "Negocios"};
        cbTipo = new JComboBox<>(tipos); // desplegable con los tipos de pauqetes
        add(cbTipo);

        add(new JLabel("Opciones extra:"));
        chkVuelo = new JCheckBox("Incluye Vuelo"); // boton para incluir vuelo 
        add(chkVuelo);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnVolver = new JButton("Volver al Menú");

        //guardar 
        btnGuardar.addActionListener(e -> {
            String destino = txtDestino.getText();
            String tipo = (String) cbTipo.getSelectedItem();
            boolean vuelo = chkVuelo.isSelected();

            // validamos si escribio algo en el destino 
            if(destino.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar un destino.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // confirmacion de que estamos seguros de registrar el paquete 
            int confirmacion = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro de registrar este paquete a " + destino + "?", 
                "Confirmar Registro", JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                sistema.agregarPaquete(new PaqueteTuristico(destino, tipo, vuelo));
                JOptionPane.showMessageDialog(this, "Paquete guardado exitosamente.");
                txtDestino.setText(""); //limpiamos 
            }
        });

        // boton de volver 
        btnVolver.addActionListener(e -> {
            cambiarVista(new MenuPrincipalVista(sistema));
        });

        add(btnGuardar);
        add(btnVolver);
    }
}