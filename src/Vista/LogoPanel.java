package Vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Shape;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;


public class LogoPanel extends JPanel {

    private static final int ANCHO_BASE = 250;
    private static final int ALTO_BASE = 64;

    private final double escala;

    public LogoPanel(double escala) {
        this.escala = escala;
        setOpaque(false);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension((int) (ANCHO_BASE * escala), (int) (ALTO_BASE * escala));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = EstilosCaliPass.suavizar(g);
        g2.scale(escala, escala);

        Font fCali = EstilosCaliPass.fuente(Font.BOLD, 34f);
        Font fLema = EstilosCaliPass.conTracking(EstilosCaliPass.fuente(Font.BOLD, 9.5f), 0.16f);

        g2.setFont(fCali);
        FontMetrics fmTitulo = g2.getFontMetrics();
        int anchoCali = fmTitulo.stringWidth("Cali");
        int anchoPass = fmTitulo.stringWidth("Pass");
        FontMetrics fmLema = g2.getFontMetrics(fLema);
        int anchoLema = fmLema.stringWidth("BOLETERÍA & CONCIERTOS");
        int anchoTexto = Math.max(anchoCali + anchoPass, anchoLema);
        int anchoTotal = 66 + anchoTexto;
        double xInicio = Math.max(0, (getWidth() / escala - anchoTotal) / 2.0);
        double yInicio = Math.max(0, (getHeight() / escala - 56) / 2.0);

        dibujarIcono(g2, xInicio, yInicio, 56);

        int xTexto = (int) xInicio + 66;
        int yBase = (int) yInicio + 34;
        g2.setFont(fCali);
        g2.setColor(EstilosCaliPass.CARBON);
        g2.drawString("Cali", xTexto, yBase);
        g2.setColor(EstilosCaliPass.AZUL);
        g2.drawString("Pass", xTexto + anchoCali, yBase);

        g2.setFont(fLema);
        g2.setColor(EstilosCaliPass.AZUL);
        g2.drawString("BOLETERÍA & CONCIERTOS", xTexto + 1, yBase + 17);
        g2.dispose();
    }

    
    public static void dibujarIcono(Graphics2D g, double x, double y, double s) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(x, y);
        g2.scale(s / 56.0, s / 56.0);

        Shape fondo = new RoundRectangle2D.Double(0, 0, 56, 56, 16, 16);
        g2.setColor(EstilosCaliPass.AZUL);
        g2.fill(fondo);

        
        g2.setClip(fondo);
        g2.setColor(new Color(1, 82, 173, 150));
        g2.fill(new Ellipse2D.Double(-14, 38, 84, 40));
        g2.setClip(null);

        
        Area boleta = new Area(new RoundRectangle2D.Double(8, 13, 40, 30, 7, 7));
        boleta.subtract(new Area(new Ellipse2D.Double(3.5, 23.5, 9, 9)));
        boleta.subtract(new Area(new Ellipse2D.Double(43.5, 23.5, 9, 9)));
        g2.setColor(Color.WHITE);
        g2.fill(boleta);

        
        double[] alturas = {8, 16, 22, 14, 8};
        g2.setColor(EstilosCaliPass.AZUL);
        for (int i = 0; i < alturas.length; i++) {
            double cx = 18 + i * 5;
            g2.fill(new RoundRectangle2D.Double(cx - 1.5, 28 - alturas[i] / 2.0, 3, alturas[i], 3, 3));
        }
        g2.dispose();
    }

   
    public static Image iconoImagen(int tamano) {
        BufferedImage img = new BufferedImage(tamano, tamano, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = EstilosCaliPass.suavizar(img.getGraphics());
        dibujarIcono(g2, 0, 0, tamano);
        g2.dispose();
        return img;
    }
}
