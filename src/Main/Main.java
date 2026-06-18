
package main;
import modelo.AgenciaViajes;
import vista.MenuPrincipalVista;

public class Main {
    public static void main(String[] args) {
      
        AgenciaViajes miAgencia = new AgenciaViajes();
        
        MenuPrincipalVista menu = new MenuPrincipalVista(miAgencia);
        menu.setVisible(true);
    }
}