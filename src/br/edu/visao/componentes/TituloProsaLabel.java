package br.edu.visao.componentes;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JComponent;

public class TituloProsaLabel extends JComponent {
    private static final long serialVersionUID = 1L;

    public TituloProsaLabel() {
        setPreferredSize(new java.awt.Dimension(520, 74));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        Font font = new Font("Monospaced", Font.BOLD, 42);
        g.setFont(font);
        FontMetrics fm = g.getFontMetrics();
        String prosa = "PROSA";
        String code = "CODE";
        int espaco = fm.charWidth(' ');
        int largura = fm.stringWidth(prosa) + espaco + fm.stringWidth(code);
        int x = (getWidth() - largura) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

        g.setColor(PaletaProsa.PRETO);
        g.drawString(prosa, x + 4, y + 4);
        g.drawString(code, x + fm.stringWidth(prosa) + espaco + 4, y + 4);
        g.setColor(new java.awt.Color(0xD5DBD7));
        g.drawString(prosa, x, y);
        g.setColor(PaletaProsa.VERDE_TEXTO);
        g.drawString(code, x + fm.stringWidth(prosa) + espaco, y);
        g.dispose();
    }
}
