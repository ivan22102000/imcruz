
package loginmvc;

import controlador.LoginController;
import vista.Login;
public class LoginMVC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Login vista = new Login();
        LoginController controlador = new LoginController(vista);
        vista.setVisible(true);
    }
    
}
