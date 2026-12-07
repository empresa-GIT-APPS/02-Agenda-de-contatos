package br.edu.visao.componentes;

import java.awt.BasicStroke;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import javax.swing.JButton;

public class BotaoRetro extends JButton {
    private static final long serialVersionUID = 1L;

    private static final int SOMBRA = 3;

    public BotaoRetro(String texto, java.awt.Color cor) {
        super(texto);
        setFont(PaletaProsa.FONTE);
        setForeground(PaletaProsa.PRETO);
        setBackground(cor);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setMargin(new java.awt.Insets(8, 14, 8, 14));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        boolean pressionado = getModel().isPressed();
        int deslocamento = pressionado ? 1 : 0;
        int largura = getWidth() - SOMBRA - 1;
        int altura = getHeight() - SOMBRA - 1;
        g.setColor(PaletaProsa.PRETO);
        g.fillRect(SOMBRA, SOMBRA, largura, altura);
        g.setColor(isEnabled() ? getBackground() : PaletaProsa.CARTAO.darker());
        g.fillRect(deslocamento, deslocamento, largura, altura);
        g.setColor(PaletaProsa.PRETO);
        g.setStroke(new BasicStroke(2));
        g.drawRect(deslocamento + 1, deslocamento + 1, largura - 2, altura - 2);

        g.setFont(getFont());
        g.setColor(getForeground());
        FontMetrics fm = g.getFontMetrics();
        Rectangle2D bounds = fm.getStringBounds(getText(), g);
        int x = (getWidth() - (int) bounds.getWidth() - SOMBRA) / 2 + deslocamento;
        int y = (getHeight() - SOMBRA - fm.getHeight()) / 2 + fm.getAscent() + deslocamento;
        g.drawString(getText(), x, y);
        g.dispose();
    }
}
