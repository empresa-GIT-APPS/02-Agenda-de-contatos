package br.edu.visao.componentes;

import javax.swing.JTextField;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class CampoTextoRetro extends JTextField {
    private static final long serialVersionUID = 1L;

    public CampoTextoRetro(int colunas) {
        super(colunas);
        setFont(PaletaProsa.FONTE);
        setForeground(PaletaProsa.PRETO);
        setBackground(PaletaProsa.CAMPO);
        setCaretColor(PaletaProsa.PRETO);
        setBorder(new CompoundBorder(new LineBorder(PaletaProsa.PRETO, 2), new EmptyBorder(7, 9, 7, 9)));
    }
}
