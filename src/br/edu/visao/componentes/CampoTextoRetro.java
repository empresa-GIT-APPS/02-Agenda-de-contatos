package br.edu.visao.componentes;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import javax.swing.JTextField;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class CampoTextoRetro extends JTextField {
    private static final long serialVersionUID = 1L;
    private String placeholder = "";

    public CampoTextoRetro(int colunas) {
        super(colunas);
        setFont(PaletaProsa.FONTE);
        setForeground(PaletaProsa.PRETO);
        setBackground(PaletaProsa.CAMPO);
        setCaretColor(PaletaProsa.PRETO);
        setBorder(new CompoundBorder(new LineBorder(PaletaProsa.PRETO, 2), new EmptyBorder(7, 9, 7, 9)));
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder == null ? "" : placeholder;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        if (!placeholder.isEmpty() && getText().isEmpty() && !isFocusOwner()) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setFont(getFont());
            g.setColor(new Color(0x6F7872));
            FontMetrics metrics = g.getFontMetrics();
            Insets insets = getInsets();
            int y = (getHeight() - metrics.getHeight()) / 2 + metrics.getAscent();
            g.drawString(placeholder, insets.left + 1, y);
            g.dispose();
        }
    }
}
