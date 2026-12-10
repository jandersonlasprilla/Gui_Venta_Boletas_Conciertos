package Vista;

import Modelo.Compra;
import Modelo.Compra.MetodoPago;
import Modelo.Concierto;
import Servicio.AuthService;
import Servicio.VentaService;
import Vista.EstilosCaliPass.BotonRedondeado;
import Vista.EstilosCaliPass.PanelRedondeado;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GradientPaint;
import java.awt.Insets;
import java.awt.BasicStroke;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;


public class PrincipalFrame extends JFrame {

    private static final String VISTA_EVENTOS = "eventos";
    private static final String VISTA_COMPRA = "compra";

    private static final Color[][] DEGRADADOS = {
        {EstilosCaliPass.AZUL, EstilosCaliPass.AZUL_OSCURO},
        {EstilosCaliPass.CARBON, EstilosCaliPass.AZUL},
        {EstilosCaliPass.AZUL_OSCURO, EstilosCaliPass.CARBON},
        {EstilosCaliPass.AZUL, EstilosCaliPass.CARBON},
        {EstilosCaliPass.CARBON, EstilosCaliPass.AZUL_OSCURO}
    };

    private final String usuario;
    private final AuthService auth;
    private final VentaService venta;

    private final CardLayout cartas = new CardLayout();
    private final JPanel contenido = new JPanel(cartas);

    private TabBoton tabEventos;
    private TabBoton tabCompra;
    private TabBoton tabCerrar;
    private CarruselPanel carrusel;
    private CompraPanel compraPanel;

    public PrincipalFrame(String usuario, AuthService auth, VentaService venta) {
        super("CaliPass — Boletería & Conciertos");
        this.usuario = usuario;
        this.auth = auth;
        this.venta = venta;
        construirUI();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setIconImage(LogoPanel.iconoImagen(64));
        setSize(1100, 720);
        setMinimumSize(new Dimension(1000, 690));
        setLocationRelativeTo(null);
        mostrar(VISTA_EVENTOS);
    }

    

    private void construirUI() {
        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(EstilosCaliPass.BLANCO);
        raiz.add(crearBarraSuperior(), BorderLayout.NORTH);

        carrusel = new CarruselPanel(venta.getConciertos());
        compraPanel = new CompraPanel();
        contenido.setBackground(EstilosCaliPass.BLANCO);
        contenido.add(carrusel, VISTA_EVENTOS);
        contenido.add(compraPanel, VISTA_COMPRA);
        raiz.add(contenido, BorderLayout.CENTER);
        setContentPane(raiz);
    }

    private JPanel crearBarraSuperior() {
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(EstilosCaliPass.GRIS_HIELO);
        barra.setBorder(new MatteBorder(0, 0, 1, 0, EstilosCaliPass.GRIS_BORDE));

        JPanel izquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 24, 6));
        izquierda.setOpaque(false);
        izquierda.add(new LogoPanel(0.9));
        barra.add(izquierda, BorderLayout.WEST);

        tabEventos = new TabBoton("Eventos");
        tabCompra = new TabBoton("Compra de Boletas");
        tabCerrar = new TabBoton("Cerrar sesión");
        tabEventos.addActionListener(e -> mostrar(VISTA_EVENTOS));
        tabCompra.addActionListener(e -> mostrar(VISTA_COMPRA));
        tabCerrar.addActionListener(e -> cerrarSesion());

        JLabel lblUsuario = new JLabel("Sesión: " + usuario);
        lblUsuario.setFont(EstilosCaliPass.fuente(Font.PLAIN, 12f));
        lblUsuario.setForeground(EstilosCaliPass.GRIS_TEXTO);
        lblUsuario.setBorder(new EmptyBorder(0, 0, 0, 20));

        JPanel derecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        derecha.setOpaque(false);
        derecha.add(lblUsuario);
        derecha.add(tabEventos);
        derecha.add(tabCompra);
        derecha.add(tabCerrar);
        barra.add(derecha, BorderLayout.EAST);
        return barra;
    }

    private void mostrar(String vista) {
        cartas.show(contenido, vista);
        tabEventos.setActivo(VISTA_EVENTOS.equals(vista));
        tabCompra.setActivo(VISTA_COMPRA.equals(vista));
    }

    private void irAComprar(Concierto concierto) {
        compraPanel.seleccionarEvento(concierto);
        mostrar(VISTA_COMPRA);
    }

    
    private void cerrarSesion() {
        dispose();
        new LoginFrame(auth, venta).setVisible(true);
    }

    @Override
    public void dispose() {
        if (carrusel != null) {
            carrusel.detener();
        }
        super.dispose();
    }

    

    private static class TabBoton extends JButton {
        private boolean activo;

        TabBoton(String texto) {
            super(texto);
            setFont(EstilosCaliPass.fuente(Font.BOLD, 14f));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        void setActivo(boolean activo) {
            this.activo = activo;
            repaint();
        }

        @Override
        public Dimension getPreferredSize() {
            FontMetrics fm = getFontMetrics(getFont());
            return new Dimension(fm.stringWidth(getText()) + 56, 76);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = EstilosCaliPass.suavizar(g);
            boolean hover = getModel().isRollover();
            if (activo) {
                g2.setColor(hover ? EstilosCaliPass.AZUL_OSCURO : EstilosCaliPass.AZUL);
                g2.fillRect(0, 0, getWidth(), getHeight());
            } else if (hover) {
                g2.setColor(EstilosCaliPass.GRIS_BORDE);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
            g2.setFont(getFont());
            g2.setColor(activo ? EstilosCaliPass.BLANCO : EstilosCaliPass.CARBON);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(getText(), (getWidth() - fm.stringWidth(getText())) / 2,
                    (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    

    private class CarruselPanel extends JPanel {
        private static final int VISIBLES = 3;

        private final Concierto[] conciertos;
        private final JPanel pista = new JPanel(new GridLayout(1, VISIBLES, 24, 0));
        private final PuntosPanel puntos;
        private final Timer temporizador;
        private int indice = 0;

        CarruselPanel(Concierto[] conciertos) {
            super(new BorderLayout(0, 14));
            this.conciertos = conciertos;
            setBackground(EstilosCaliPass.BLANCO);
            setBorder(new EmptyBorder(22, 32, 18, 32));

            JLabel titulo = new JLabel("Próximos conciertos");
            titulo.setFont(EstilosCaliPass.fuente(Font.BOLD, 26f));
            titulo.setForeground(EstilosCaliPass.CARBON);
            JLabel sub = new JLabel("Elige tu evento y compra tus boletas en la pestaña «Compra de Boletas».");
            sub.setFont(EstilosCaliPass.fuente(Font.PLAIN, 13f));
            sub.setForeground(EstilosCaliPass.GRIS_TEXTO);
            JPanel encabezado = new JPanel();
            encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
            encabezado.setOpaque(false);
            encabezado.add(titulo);
            encabezado.add(Box.createVerticalStrut(4));
            encabezado.add(sub);
            add(encabezado, BorderLayout.NORTH);

            pista.setOpaque(false);
            FlechaBoton anterior = new FlechaBoton(true);
            FlechaBoton siguiente = new FlechaBoton(false);
            anterior.addActionListener(e -> { mover(-1); reiniciarTemporizador(); });
            siguiente.addActionListener(e -> { mover(1); reiniciarTemporizador(); });

            JPanel centro = new JPanel(new BorderLayout(16, 0));
            centro.setOpaque(false);
            centro.add(centrar(anterior), BorderLayout.WEST);
            centro.add(pista, BorderLayout.CENTER);
            centro.add(centrar(siguiente), BorderLayout.EAST);
            add(centro, BorderLayout.CENTER);

            puntos = new PuntosPanel(conciertos.length);
            add(puntos, BorderLayout.SOUTH);

            temporizador = new Timer(6000, e -> mover(1));
            actualizar();
            temporizador.start();
        }

        private JPanel centrar(JButton boton) {
            JPanel p = new JPanel(new GridBagLayout());
            p.setOpaque(false);
            p.add(boton);
            return p;
        }

        private void mover(int paso) {
            indice = Math.floorMod(indice + paso, conciertos.length);
            actualizar();
        }

        private void actualizar() {
            pista.removeAll();
            for (int k = 0; k < VISIBLES; k++) {
                Concierto c = conciertos[(indice + k) % conciertos.length];
                Color[] colores = DEGRADADOS[Math.floorMod(c.getId() - 1, DEGRADADOS.length)];
                pista.add(new TarjetaConcierto(c, colores[0], colores[1], e -> irAComprar(c)));
            }
            puntos.setActual(indice);
            pista.revalidate();
            pista.repaint();
        }

        private void reiniciarTemporizador() {
            temporizador.restart();
        }

        void detener() {
            temporizador.stop();
        }
    }

    private static class TarjetaConcierto extends PanelRedondeado {
        TarjetaConcierto(Concierto c, Color c1, Color c2, ActionListener alComprar) {
            super(new BorderLayout(0, 10), EstilosCaliPass.GRIS_HIELO, EstilosCaliPass.GRIS_BORDE, 18);
            setBorder(new EmptyBorder(10, 10, 14, 10));

            add(new ImagenConcierto(c, c1, c2), BorderLayout.NORTH);

            JLabel nombre = new JLabel(c.getNombre());
            nombre.setFont(EstilosCaliPass.fuente(Font.BOLD, 17f));
            nombre.setForeground(EstilosCaliPass.CARBON);
            JLabel fecha = new JLabel("Fecha: " + c.getFechaFormateada());
            JLabel lugar = new JLabel("Lugar: " + c.getLugar() + ", Cali");
            for (JLabel l : new JLabel[] {fecha, lugar}) {
                l.setFont(EstilosCaliPass.fuente(Font.PLAIN, 13f));
                l.setForeground(EstilosCaliPass.GRIS_TEXTO);
            }
            JLabel precio = new JLabel("Desde " + Concierto.formatearMoneda(c.getPrecio()));
            precio.setFont(EstilosCaliPass.fuente(Font.BOLD, 15f));
            precio.setForeground(EstilosCaliPass.AZUL);

            JPanel info = new JPanel();
            info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
            info.setOpaque(false);
            info.setBorder(new EmptyBorder(2, 4, 0, 0));
            info.add(nombre);
            info.add(Box.createVerticalStrut(8));
            info.add(fecha);
            info.add(Box.createVerticalStrut(2));
            info.add(lugar);
            info.add(Box.createVerticalStrut(10));
            info.add(precio);
            add(info, BorderLayout.CENTER);

            BotonRedondeado comprar = new BotonRedondeado("Comprar boletas", true);
            comprar.setPreferredSize(new Dimension(100, 42));
            comprar.addActionListener(alComprar);
            add(comprar, BorderLayout.SOUTH);
        }
    }

    
    private static class ImagenConcierto extends JPanel {
        private final Concierto concierto;
        private final Color c1;
        private final Color c2;

        ImagenConcierto(Concierto concierto, Color c1, Color c2) {
            this.concierto = concierto;
            this.c1 = c1;
            this.c2 = c2;
            setOpaque(false);
            setPreferredSize(new Dimension(100, 205));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = EstilosCaliPass.suavizar(g);
            int w = getWidth();
            int h = getHeight();
            g2.setClip(new RoundRectangle2D.Float(0, 0, w, h, 14, 14));
            g2.setPaint(new GradientPaint(0, 0, c1, w, h, c2));
            g2.fillRect(0, 0, w, h);

            g2.setColor(new Color(255, 255, 255, 26));
            g2.fillOval(w - 130, -70, 210, 210);
            g2.fillOval(-60, h - 90, 170, 170);

            Random azar = new Random(concierto.getId() * 31L);
            int barras = 11;
            int ancho = 8;
            int espacio = 7;
            int total = barras * ancho + (barras - 1) * espacio;
            int x0 = (w - total) / 2;
            g2.setColor(new Color(255, 255, 255, 215));
            for (int i = 0; i < barras; i++) {
                int alto = 22 + azar.nextInt(70);
                g2.fill(new RoundRectangle2D.Float(x0 + i * (ancho + espacio), h / 2f - alto / 2f + 8, ancho, alto, ancho, ancho));
            }

            g2.setFont(EstilosCaliPass.conTracking(EstilosCaliPass.fuente(Font.BOLD, 11f), 0.2f));
            g2.setColor(Color.WHITE);
            g2.drawString(concierto.getGenero().toUpperCase(), 16, 26);
            g2.dispose();
        }
    }

    private static class PuntosPanel extends JPanel {
        private final int total;
        private int actual;

        PuntosPanel(int total) {
            this.total = total;
            setOpaque(false);
            setPreferredSize(new Dimension(100, 22));
        }

        void setActual(int actual) {
            this.actual = actual;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = EstilosCaliPass.suavizar(g);
            int d = 10;
            int sep = 12;
            int ancho = total * d + (total - 1) * sep;
            int x = (getWidth() - ancho) / 2;
            int y = (getHeight() - d) / 2;
            for (int i = 0; i < total; i++) {
                g2.setColor(i == actual ? EstilosCaliPass.AZUL : EstilosCaliPass.GRIS_BORDE);
                g2.fillOval(x + i * (d + sep), y, d, d);
            }
            g2.dispose();
        }
    }

    private static class FlechaBoton extends JButton {
        private final boolean izquierda;

        FlechaBoton(boolean izquierda) {
            this.izquierda = izquierda;
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setToolTipText(izquierda ? "Anterior" : "Siguiente");
            setPreferredSize(new Dimension(46, 46));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = EstilosCaliPass.suavizar(g);
            g2.setColor(getModel().isRollover() ? EstilosCaliPass.AZUL_OSCURO : EstilosCaliPass.AZUL);
            g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            double cx = getWidth() / 2.0;
            double cy = getHeight() / 2.0;
            double dx = izquierda ? 4 : -4;
            Path2D flecha = new Path2D.Double();
            flecha.moveTo(cx + dx, cy - 9);
            flecha.lineTo(cx - dx, cy);
            flecha.lineTo(cx + dx, cy + 9);
            g2.draw(flecha);
            g2.dispose();
        }
    }

    

    private static class FiltroNumerico extends DocumentFilter {
        private final int max;

        FiltroNumerico(int max) { this.max = max; }

        @Override
        public void insertString(FilterBypass fb, int offset, String s, AttributeSet a) throws BadLocationException {
            replace(fb, offset, 0, s, a);
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String s, AttributeSet a) throws BadLocationException {
            if (s == null) {
                super.replace(fb, offset, length, s, a);
                return;
            }
            String limpio = s.replaceAll("\\D", "");
            int permitido = max - (fb.getDocument().getLength() - length);
            if (permitido <= 0 && !limpio.isEmpty()) {
                return;
            }
            if (limpio.length() > permitido) {
                limpio = limpio.substring(0, permitido);
            }
            super.replace(fb, offset, length, limpio, a);
        }
    }

    private class CompraPanel extends JPanel {
        private static final String TEXTO_VACIO =
                "Aún no hay una compra registrada.\n\nCompleta el formulario y presiona «Registrar»;\n"
                + "aquí aparecerá toda la información de tu compra.";

        private final JTextField txtNombre = new JTextField();
        private final JTextField txtApellido = new JTextField();
        private final JTextField txtCedula = new JTextField();
        private final JComboBox<Concierto> cmbEvento;
        private final JSpinner spnCantidad = new JSpinner(
                new SpinnerNumberModel(1, 1, VentaService.MAX_BOLETAS_POR_CEDULA, 1));
        private final BotonRedondeado btnRegistrar = new BotonRedondeado("Registrar", true);
        private final BotonRedondeado btnNueva = new BotonRedondeado("Nueva compra", false);
        private final JRadioButton rbDebito = new JRadioButton(MetodoPago.DEBITO.getEtiqueta());
        private final JRadioButton rbCredito = new JRadioButton(MetodoPago.CREDITO.getEtiqueta());
        private final ButtonGroup grupoPago = new ButtonGroup();
        private final JLabel lblMensaje = new JLabel(" ");
        private final JTextArea areaInfo = new JTextArea(TEXTO_VACIO);
        private Compra compraActual;

        CompraPanel() {
            super(new BorderLayout(0, 14));
            setBackground(EstilosCaliPass.BLANCO);
            setBorder(new EmptyBorder(22, 32, 20, 32));

            cmbEvento = new JComboBox<>(venta.getConciertos());

            JLabel titulo = new JLabel("Compra de Boletas");
            titulo.setFont(EstilosCaliPass.fuente(Font.BOLD, 26f));
            titulo.setForeground(EstilosCaliPass.CARBON);
            add(titulo, BorderLayout.NORTH);

            JPanel cuerpo = new JPanel(new GridLayout(1, 2, 24, 0));
            cuerpo.setOpaque(false);
            cuerpo.add(crearFormulario());
            cuerpo.add(crearInformacion());
            add(cuerpo, BorderLayout.CENTER);

            habilitarPago(false);
            btnNueva.setEnabled(false);
        }

        private void colocar(JPanel card, java.awt.Component comp, int x, int y, int ancho, Insets insets) {
            GridBagConstraints c = new GridBagConstraints();
            c.gridx = x;
            c.gridy = y;
            c.gridwidth = ancho;
            c.weightx = 1;
            c.fill = GridBagConstraints.HORIZONTAL;
            c.anchor = GridBagConstraints.WEST;
            c.insets = insets;
            card.add(comp, c);
        }

        private JPanel crearFormulario() {
            PanelRedondeado card = new PanelRedondeado(new GridBagLayout(),
                    EstilosCaliPass.GRIS_HIELO, EstilosCaliPass.GRIS_BORDE, 18);
            card.setBorder(new EmptyBorder(20, 22, 16, 22));

            Insets izq = new Insets(0, 0, 4, 8);
            Insets der = new Insets(0, 8, 4, 0);
            Insets izqC = new Insets(0, 0, 12, 8);
            Insets derC = new Insets(0, 8, 12, 0);
            Insets completo = new Insets(0, 0, 4, 0);
            Insets completoC = new Insets(0, 0, 12, 0);

            EstilosCaliPass.estilizarCampo(txtNombre);
            EstilosCaliPass.estilizarCampo(txtApellido);
            EstilosCaliPass.estilizarCampo(txtCedula);
            ((AbstractDocument) txtCedula.getDocument()).setDocumentFilter(new FiltroNumerico(10));
            EstilosCaliPass.estilizarCombo(cmbEvento);
            EstilosCaliPass.estilizarSpinner(spnCantidad);

            colocar(card, EstilosCaliPass.etiqueta("Primer nombre"), 0, 0, 1, izq);
            colocar(card, EstilosCaliPass.etiqueta("Primer apellido"), 1, 0, 1, der);
            colocar(card, txtNombre, 0, 1, 1, izqC);
            colocar(card, txtApellido, 1, 1, 1, derC);

            colocar(card, EstilosCaliPass.etiqueta("Cédula"), 0, 2, 2, completo);
            colocar(card, txtCedula, 0, 3, 2, completoC);

            colocar(card, EstilosCaliPass.etiqueta("Evento"), 0, 4, 2, completo);
            colocar(card, cmbEvento, 0, 5, 2, completoC);

            colocar(card, EstilosCaliPass.etiqueta("Cantidad de boletas"), 0, 6, 2, completo);
            JPanel filaCantidad = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
            filaCantidad.setBackground(EstilosCaliPass.GRIS_HIELO);
            filaCantidad.add(spnCantidad);
            PanelRedondeado aviso = new PanelRedondeado(new FlowLayout(FlowLayout.CENTER, 10, 9),
                    EstilosCaliPass.BLANCO, EstilosCaliPass.AZUL, 12);
            JLabel lblAviso = new JLabel("Máximo " + VentaService.MAX_BOLETAS_POR_CEDULA + " boletas por cédula");
            lblAviso.setFont(EstilosCaliPass.fuente(Font.BOLD, 12f));
            lblAviso.setForeground(EstilosCaliPass.AZUL_OSCURO);
            aviso.add(lblAviso);
            filaCantidad.add(aviso);
            colocar(card, filaCantidad, 0, 7, 2, new Insets(0, -12, 14, 0));

            btnRegistrar.setPreferredSize(new Dimension(100, 44));
            btnNueva.setPreferredSize(new Dimension(100, 44));
            btnRegistrar.addActionListener(e -> registrar());
            btnNueva.addActionListener(e -> nuevaCompra());
            colocar(card, btnRegistrar, 0, 8, 1, new Insets(0, 0, 16, 8));
            colocar(card, btnNueva, 1, 8, 1, new Insets(0, 8, 16, 0));

            colocar(card, EstilosCaliPass.etiqueta("Método de pago"), 0, 9, 2, completo);
            for (JRadioButton rb : new JRadioButton[] {rbDebito, rbCredito}) {
                rb.setFont(EstilosCaliPass.fuente(Font.PLAIN, 14f));
                rb.setForeground(EstilosCaliPass.CARBON);
                rb.setOpaque(false);
                rb.setFocusPainted(false);
                rb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                grupoPago.add(rb);
            }
            rbDebito.addActionListener(e -> pagar(MetodoPago.DEBITO));
            rbCredito.addActionListener(e -> pagar(MetodoPago.CREDITO));
            JPanel filaPago = new JPanel(new GridLayout(1, 2, 12, 0));
            filaPago.setOpaque(false);
            filaPago.add(rbDebito);
            filaPago.add(rbCredito);
            colocar(card, filaPago, 0, 10, 2, new Insets(0, 0, 6, 0));

            lblMensaje.setFont(EstilosCaliPass.fuente(Font.BOLD, 12f));
            colocar(card, lblMensaje, 0, 11, 2, new Insets(4, 0, 0, 0));

            GridBagConstraints relleno = new GridBagConstraints();
            relleno.gridx = 0;
            relleno.gridy = 12;
            relleno.gridwidth = 2;
            relleno.weighty = 1;
            relleno.fill = GridBagConstraints.BOTH;
            JPanel vacio = new JPanel();
            vacio.setOpaque(false);
            card.add(vacio, relleno);
            return card;
        }

        private JPanel crearInformacion() {
            PanelRedondeado card = new PanelRedondeado(new BorderLayout(0, 12),
                    EstilosCaliPass.GRIS_HIELO, EstilosCaliPass.GRIS_BORDE, 18);
            card.setBorder(new EmptyBorder(20, 22, 20, 22));

            JLabel titulo = new JLabel("Información de la compra");
            titulo.setFont(EstilosCaliPass.fuente(Font.BOLD, 17f));
            titulo.setForeground(EstilosCaliPass.CARBON);
            card.add(titulo, BorderLayout.NORTH);

            areaInfo.setEditable(false);
            areaInfo.setLineWrap(true);
            areaInfo.setWrapStyleWord(true);
            areaInfo.setFont(EstilosCaliPass.fuente(Font.PLAIN, 14f));
            areaInfo.setForeground(EstilosCaliPass.CARBON);
            areaInfo.setBackground(EstilosCaliPass.BLANCO);
            areaInfo.setMargin(new Insets(14, 16, 14, 16));
            JScrollPane scroll = new JScrollPane(areaInfo);
            scroll.setBorder(new LineBorder(EstilosCaliPass.GRIS_BORDE, 1));
            card.add(scroll, BorderLayout.CENTER);
            return card;
        }

       

        private void registrar() {
            try {
                Compra c = venta.registrarCompra(
                        txtNombre.getText(), txtApellido.getText(), txtCedula.getText(),
                        (Concierto) cmbEvento.getSelectedItem(), (Integer) spnCantidad.getValue());
                compraActual = c;
                bloquearFormulario(true);
                habilitarPago(true);
                btnNueva.setEnabled(true);
                mostrarInfo(c);
                mostrarMensaje("Registro exitoso. Elige el método de pago.", false);
            } catch (IllegalArgumentException ex) {
                mostrarMensaje(ex.getMessage(), true);
            }
        }

        private void pagar(MetodoPago metodo) {
            if (compraActual == null) {
                return;
            }
            venta.seleccionarPago(compraActual, metodo);
            mostrarInfo(compraActual);
            mostrarMensaje("Pago con " + metodo.getEtiqueta() + " seleccionado. ¡Gracias por tu compra!", false);
        }

        private void nuevaCompra() {
            compraActual = null;
            txtNombre.setText("");
            txtApellido.setText("");
            txtCedula.setText("");
            cmbEvento.setSelectedIndex(0);
            spnCantidad.setValue(1);
            grupoPago.clearSelection();
            bloquearFormulario(false);
            habilitarPago(false);
            btnNueva.setEnabled(false);
            areaInfo.setText(TEXTO_VACIO);
            mostrarMensaje(" ", false);
            txtNombre.requestFocusInWindow();
        }

        void seleccionarEvento(Concierto concierto) {
            if (compraActual == null) {
                cmbEvento.setSelectedItem(concierto);
            }
        }

        private void bloquearFormulario(boolean bloquear) {
            txtNombre.setEnabled(!bloquear);
            txtApellido.setEnabled(!bloquear);
            txtCedula.setEnabled(!bloquear);
            cmbEvento.setEnabled(!bloquear);
            spnCantidad.setEnabled(!bloquear);
            btnRegistrar.setEnabled(!bloquear);
        }

        private void habilitarPago(boolean habilitar) {
            rbDebito.setEnabled(habilitar);
            rbCredito.setEnabled(habilitar);
        }

        private void mostrarMensaje(String texto, boolean error) {
            lblMensaje.setForeground(error ? EstilosCaliPass.ERROR : EstilosCaliPass.AZUL_OSCURO);
            lblMensaje.setText("<html><body style='width:370px'>" + texto + "</body></html>");
        }

        private void mostrarInfo(Compra c) {
            Concierto e = c.getConcierto();
            String pago = c.estaPagada() ? c.getMetodoPago().getEtiqueta() : "Pendiente de selección";
            String estado = c.estaPagada() ? "PAGADA" : "REGISTRADA — pendiente de pago";
            int acumuladas = venta.boletasCompradas(c.getCedula());
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("COMPRA N° %04d%n%n", c.getId()));
            sb.append("Cliente:  ").append(c.getNombreCompleto()).append('\n');
            sb.append("Cédula:  ").append(c.getCedula()).append("\n\n");
            sb.append("Evento:  ").append(e.getNombre()).append('\n');
            sb.append("Fecha:  ").append(e.getFechaFormateada()).append('\n');
            sb.append("Lugar:  ").append(e.getLugar()).append(", Cali\n\n");
            sb.append("Boletas:  ").append(c.getCantidad())
              .append("   (cédula: ").append(acumuladas).append(" de ")
              .append(VentaService.MAX_BOLETAS_POR_CEDULA).append(")\n");
            sb.append("Valor unitario:  ").append(Concierto.formatearMoneda(e.getPrecio())).append('\n');
            sb.append("TOTAL:  ").append(Concierto.formatearMoneda(c.getTotal())).append("\n\n");
            sb.append("Método de pago:  ").append(pago).append('\n');
            sb.append("Estado:  ").append(estado).append('\n');
            sb.append("Registrada el:  ").append(c.getFechaRegistroFormateada());
            areaInfo.setText(sb.toString());
            areaInfo.setCaretPosition(0);
        }
    }
}
