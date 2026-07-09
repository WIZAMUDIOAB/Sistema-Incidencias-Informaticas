package principal;

import controlador.ControlLogin;
import vista.Login;

public class Main {
    public static void main(String[] args) {
        // Ejecución profesional mediante controladores
        Login formularioLogin = new Login();
        ControlLogin controlador = new ControlLogin(formularioLogin);
        
        controlador.inicializarVista();
    }
}