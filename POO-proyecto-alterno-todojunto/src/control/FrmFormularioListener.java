package control;

import gui.FrmFormulario;
import gui.IFrmCrearFormulario;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDesktopPane;

/**
 *
 * @author hp
 */
public class FrmFormularioListener implements ActionListener {
    private FrmFormulario frmFormulario;

    public FrmFormularioListener(FrmFormulario frmFormulario) {
        this.frmFormulario = frmFormulario;
        addListeners();
    }
    
    private void addListeners(){
        frmFormulario.getBtnCrear().addActionListener(this);
        frmFormulario.getBtnMostrar().addActionListener(this);
        frmFormulario.getBtnSalir().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource() == frmFormulario.getBtnCrear()){
            frmFormulario.mostrarIFrmCrearFormulario();
       } else if(e.getSource() == frmFormulario.getBtnSalir()){
           System.exit(0);
       }
    }
    public void mostrarIFrmCrearFormulario() {
        IFrmCrearFormulario internalFrame = new IFrmCrearFormulario();
        frmFormulario.getDesktopPane().add(internalFrame);
        internalFrame.setVisible(true);
    }
}
