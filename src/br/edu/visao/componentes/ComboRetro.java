package br.edu.visao.componentes;

import javax.swing.JComboBox;
import javax.swing.border.LineBorder;

public class ComboRetro extends JComboBox<String> {
    private static final long serialVersionUID = 1L;

    public ComboRetro(String[] opcoes) {
        super(opcoes);
        setFont(PaletaProsa.FONTE);
        setForeground(PaletaProsa.PRETO);
        setBackground(PaletaProsa.CAMPO);
        setBorder(new LineBorder(PaletaProsa.PRETO, 2));
        setFocusable(false);
    }
}
