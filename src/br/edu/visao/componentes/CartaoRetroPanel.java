package br.edu.visao.componentes;

import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class CartaoRetroPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private static final int DESLOCAMENTO_SOMBRA = 6;

    public CartaoRetroPanel() {
        setOpaque(false);
        setBackground(PaletaProsa.CARTAO);
        setBorder(new EmptyBorder(16, 16, 22, 22));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        int largura = getWidth() - DESLOCAMENTO_SOMBRA - 1;
        int altura = getHeight() - DESLOCAMENTO_SOMBRA - 1;
        g.setColor(PaletaProsa.PRETO);
        g.fillRect(DESLOCAMENTO_SOMBRA, DESLOCAMENTO_SOMBRA, largura, altura);
        g.setColor(getBackground());
        g.fillRect(0, 0, largura, altura);
        g.setColor(PaletaProsa.PRETO);
        g.setStroke(new BasicStroke(3));
        g.drawRect(1, 1, largura - 2, altura - 2);
        g.dispose();
        super.paintComponent(graphics);
    }
}
