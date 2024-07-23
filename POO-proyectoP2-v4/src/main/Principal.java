
package main;

import control.FrmFormularioListener;
import gui.FrmFormulario;

/**
 *
 * @author kevin zh - 18 de julio - 19:10 horas
 */
public class Principal {
    public static void main(String [] args){
        FrmFormulario frmFormulario = new FrmFormulario();
        FrmFormularioListener listener = new FrmFormularioListener(frmFormulario);
        frmFormulario.setVisible(true);
    }
}
