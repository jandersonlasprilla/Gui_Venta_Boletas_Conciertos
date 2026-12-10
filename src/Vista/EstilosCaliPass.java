package Vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.RenderingHints;
import java.awt.Rectangle;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.font.TextAttribute;
import java.awt.geom.Area;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.text.JTextComponent;


public final class EstilosCaliPass {

    private EstilosCaliPass() { }

    
    public static final Color BLANCO = new Color(0xFFFFFF);
    public static final Color GRIS_HIELO = new Color(0xF4F6F8);
    public static final Color GRIS_BORDE = new Color(0xE5E7EB);
    public static final Color CARBON = new Color(0x1F262D);
    public static final Color AZUL = new Color(0x026CDF);
    public static final Color AZUL_OSCURO = new Color(0x0152AD);
    public static final Color GRIS_TEXTO = new Color(0x6B7280);
    public static final Color ERROR = new Color(0xC62828);

   
    private static final String FAMILIA = "Segoe UI";

    public static Font fuente(int estilo, float tamano) {
        return new Font(FAMILIA, estilo, 12).deriveFont(tamano);
    }

    public static Font conTracking(Font f, float tracking) {
        Map<TextAttribute, Object> atributos = new HashMap<>();
        atributos.put(TextAttribute.TRACKING, tracking);
        return f.deriveFont(atributos);
    }

   
    public static Graphics2D suavizar(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        return g2;
    }

    public static JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(fuente(Font.BOLD, 13f));
        l.setForeground(CARBON);
        return l;
    }

    public static void estilizarCampo(JTextComponent campo) {
        campo.setFont(fuente(Font.PLAIN, 14f));
        campo.setForeground(CARBON);
        campo.setBackground(BLANCO);
        campo.setCaretColor(AZUL);
        campo.setSelectionColor(new java.awt.Color(0xCCE1FA));
        campo.setSelectedTextColor(CARBON);
        campo.setDisabledTextColor(GRIS_TEXTO);
        campo.setPreferredSize(new Dimension(100, 40));
        aplicarBorde(campo, GRIS_BORDE);
        campo.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { aplicarBorde(campo, AZUL); }
            @Override public void focusLost(FocusEvent e) { aplicarBorde(campo, GRIS_BORDE); }
        });
    }

    private static void aplicarBorde(JComponent c, Color color) {
        c.setBorder(BorderFactory.createCompoundBorder(
                new BordeRedondeado(color, 10), new EmptyBorder(8, 12, 8, 12)));
    }

    public static void estilizarCombo(JComboBox<?> combo) {
        combo.setFont(fuente(Font.PLAIN, 14f));
        combo.setBackground(BLANCO);
        combo.setForeground(CARBON);
        combo.setBorder(new LineBorder(GRIS_BORDE, 1));
        combo.setPreferredSize(new Dimension(100, 40));
        combo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        combo.setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(javax.swing.JList<?> lista, Object valor, int indice,
                                                          boolean seleccionado, boolean foco) {
                JLabel l = (JLabel) super.getListCellRendererComponent(lista, valor, indice, seleccionado, foco);
                l.setBorder(new EmptyBorder(0, 8, 0, 8));
                if (indice < 0 && !combo.isEnabled()) {
                    l.setForeground(GRIS_TEXTO);
                    l.setBackground(GRIS_HIELO);
                }
                return l;
            }
        });
    }

    public static void estilizarSpinner(JSpinner spinner) {
        spinner.setFont(fuente(Font.BOLD, 14f));
        spinner.setBorder(new LineBorder(GRIS_BORDE, 1));
        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            JTextComponent tf = ((JSpinner.DefaultEditor) editor).getTextField();
            tf.setFont(fuente(Font.BOLD, 14f));
            tf.setForeground(CARBON);
            tf.setBackground(BLANCO);
            tf.setEditable(false);
            tf.setDisabledTextColor(GRIS_TEXTO);
        }
        spinner.setPreferredSize(new Dimension(90, 40));
    }

    
    public static class BordeRedondeado extends AbstractBorder {
        private final Color color;
        private final int radio;

        public BordeRedondeado(Color color, int radio) {
            this.color = color;
            this.radio = radio;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = suavizar(g);
            Color fondoPadre = c.getParent() != null ? c.getParent().getBackground() : BLANCO;
            Area esquinas = new Area(new Rectangle2D.Float(x, y, w, h));
            esquinas.subtract(new Area(new RoundRectangle2D.Float(x + 0.5f, y + 0.5f, w - 1f, h - 1f, radio, radio)));
            g2.setColor(fondoPadre);
            g2.fill(esquinas);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1.4f));
            g2.draw(new RoundRectangle2D.Float(x + 0.7f, y + 0.7f, w - 1.4f, h - 1.4f, radio, radio));
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(2, 2, 2, 2);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.set(2, 2, 2, 2);
            return insets;
        }
    }

    
    public static class BotonRedondeado extends JButton {
        private final boolean primario;
        private final int radio = 12;

        public BotonRedondeado(String texto, boolean primario) {
            super(texto);
            this.primario = primario;
            setFont(fuente(Font.BOLD, 14f));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setMargin(new Insets(0, 0, 0, 0));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        public Dimension getPreferredSize() {
            if (isPreferredSizeSet()) {
                return super.getPreferredSize();
            }
            FontMetrics fm = getFontMetrics(getFont());
            return new Dimension(fm.stringWidth(getText()) + 44, 44);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = suavizar(g);
            ButtonModel m = getModel();
            boolean activo = m.isRollover() || m.isPressed();
            Color fondo;
            Color texto;
            if (!isEnabled()) {
                fondo = GRIS_BORDE;
                texto = GRIS_TEXTO;
            } else if (primario) {
                fondo = activo ? AZUL_OSCURO : AZUL;
                texto = BLANCO;
            } else {
                fondo = activo ? AZUL_OSCURO : BLANCO;
                texto = activo ? BLANCO : AZUL;
            }
            g2.setColor(fondo);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radio, radio);
            if (!primario && isEnabled()) {
                g2.setColor(AZUL);
                g2.setStroke(new BasicStroke(1.6f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, radio, radio);
            }
            g2.setFont(getFont());
            g2.setColor(texto);
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }

   
    public static class PanelRedondeado extends JPanel {
        private final Color relleno;
        private final Color borde;
        private final int radio;

        public PanelRedondeado(LayoutManager layout, Color relleno, Color borde, int radio) {
            super(layout);
            this.relleno = relleno;
            this.borde = borde;
            this.radio = radio;
            setOpaque(false);
            setBackground(relleno);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = suavizar(g);
            g2.setColor(relleno);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radio, radio);
            g2.setColor(borde);
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radio, radio);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
