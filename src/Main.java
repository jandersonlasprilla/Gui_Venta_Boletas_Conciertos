import Servicio.AuthService;
import Servicio.VentaService;
import Vista.LoginFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;


public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignorada) {
                
            }
            new LoginFrame(new AuthService(), new VentaService()).setVisible(true);
        });
    }
}
