package appjavagrafico01;

import appjavagrafico01.controlador.LoginViewController;
import appjavagrafico01.vista.LoginView;

public class App {
    public static void main(String[] args) {
        // 1. Instanciamos la vista gráfica del Login
        LoginView vistaLogin = new LoginView();
        
        // 2. Instanciamos el controlador y le inyectamos la vista
        LoginViewController controlador = new LoginViewController(vistaLogin);
        
        // 3. Centramos la ventana en pantalla y la mostramos
        vistaLogin.setLocationRelativeTo(null);
        vistaLogin.setVisible(true);
    }
}