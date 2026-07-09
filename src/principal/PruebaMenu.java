package principal;

import controlador.ControladorMenuPrincipal;
import vista.FrmMenuPrincipal;

public class PruebaMenu {
    public static void main(String[] args) {
        // 1. Creamos tu ventana (Vista)
        FrmMenuPrincipal vista = new FrmMenuPrincipal();
        
        // 2. Creamos tu cerebro (Controlador) y le pasamos un nombre de prueba
        ControladorMenuPrincipal controlador = new ControladorMenuPrincipal(vista, "Víctor Vásquez (Prueba)");
        
        // 3. Hacemos visible la ventana
        vista.setVisible(true);
    }
}