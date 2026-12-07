package br.edu.visao.componentes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class FundoFaixasVerdesPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private static final Color[] FAIXAS = {
        PaletaProsa.VERDE_TOPO, PaletaProsa.VERDE_2,
        PaletaProsa.VERDE_3, PaletaProsa.VERDE_BASE
    };

    public FundoFaixasVerdesPanel() {
        setOpaque(true);
        setBackground(PaletaProsa.VERDE_BASE);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        int faixaAnterior = 0;
        for (int i = 0; i < FAIXAS.length; i++) {
            int limite = (i + 1) * getHeight() / FAIXAS.length;
            g.setColor(FAIXAS[i]);
            g.fillRect(0, faixaAnterior, getWidth(), limite - faixaAnterior);
            faixaAnterior = limite;
        }
        g.dispose();
    }
}
