package Vista;

import Servicio.AuthService;
import Servicio.VentaService;
import Vista.EstilosCaliPass.BotonRedondeado;
import Vista.EstilosCaliPass.PanelRedondeado;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;


public class LoginFrame extends JFrame {

    private final AuthService auth;
    private final VentaService venta;

    private final JTextField txtUsuario = new JTextField();
    private final JPasswordField txtClave = new JPasswordField();
    private final JLabel lblError = new JLabel(" ", SwingConstants.CENTER);
    private final BotonRedondeado btnIngresar = new BotonRedondeado("Iniciar sesión", true);

    public LoginFrame(AuthService auth, VentaService venta) {
        super("CaliPass — Iniciar sesión");
        this.auth = auth;
        this.venta = venta;
        construirUI();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setIconImage(LogoPanel.iconoImagen(64));
        setSize(520, 680);
        setMinimumSize(new Dimension(480, 640));
        setLocationRelativeTo(null);
    }

    private void construirUI() {
        JPanel fondo = new JPanel(new GridBagLayout());
        fondo.setBackground(EstilosCaliPass.BLANCO);

        PanelRedondeado tarjeta = new PanelRedondeado(new GridBagLayout(),
                EstilosCaliPass.GRIS_HIELO, EstilosCaliPass.GRIS_BORDE, 22);
        tarjeta.setBorder(BorderFactory.createEmptyBorder(32, 36, 32, 36));
        tarjeta.setPreferredSize(new Dimension(410, 560));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        c.gridy = fila++;
        c.fill = GridBagConstraints.NONE;
        c.insets = new Insets(0, 0, 18, 0);
        tarjeta.add(new LogoPanel(1.0), c);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Bienvenido", SwingConstants.CENTER);
        titulo.setFont(EstilosCaliPass.fuente(Font.BOLD, 24f));
        titulo.setForeground(EstilosCaliPass.CARBON);
        c.gridy = fila++;
        c.insets = new Insets(0, 0, 4, 0);
        tarjeta.add(titulo, c);

        JLabel sub = new JLabel("Ingresa tus credenciales para continuar", SwingConstants.CENTER);
        sub.setFont(EstilosCaliPass.fuente(Font.PLAIN, 13f));
        sub.setForeground(EstilosCaliPass.GRIS_TEXTO);
        c.gridy = fila++;
        c.insets = new Insets(0, 0, 22, 0);
        tarjeta.add(sub, c);

        c.gridy = fila++;
        c.insets = new Insets(0, 0, 6, 0);
        tarjeta.add(EstilosCaliPass.etiqueta("Usuario"), c);

        EstilosCaliPass.estilizarCampo(txtUsuario);
        c.gridy = fila++;
        c.insets = new Insets(0, 0, 14, 0);
        tarjeta.add(txtUsuario, c);

        c.gridy = fila++;
        c.insets = new Insets(0, 0, 6, 0);
        tarjeta.add(EstilosCaliPass.etiqueta("Contraseña"), c);

        EstilosCaliPass.estilizarCampo(txtClave);
        txtClave.setEchoChar('\u25CF');
        c.gridy = fila++;
        c.insets = new Insets(0, 0, 8, 0);
        tarjeta.add(txtClave, c);

        lblError.setFont(EstilosCaliPass.fuente(Font.BOLD, 12f));
        lblError.setForeground(EstilosCaliPass.ERROR);
        c.gridy = fila++;
        c.insets = new Insets(0, 0, 10, 0);
        tarjeta.add(lblError, c);

        btnIngresar.setPreferredSize(new Dimension(100, 46));
        btnIngresar.addActionListener(e -> iniciarSesion());
        c.gridy = fila++;
        c.insets = new Insets(0, 0, 0, 0);
        tarjeta.add(btnIngresar, c);

        fondo.add(tarjeta);
        setContentPane(fondo);
        getRootPane().setDefaultButton(btnIngresar); // Enter = iniciar sesión
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText().trim();
        char[] clave = txtClave.getPassword();
        boolean valido = auth.autenticar(usuario, clave);
        Arrays.fill(clave, '\0');

        if (valido) {
            dispose();
            new PrincipalFrame(usuario, auth, venta).setVisible(true); // abre la 2.ª ventana
        } else {
            lblError.setText("Usuario o contraseña incorrectos");
            txtClave.setText("");
            txtClave.requestFocusInWindow();
        }
    }
}
