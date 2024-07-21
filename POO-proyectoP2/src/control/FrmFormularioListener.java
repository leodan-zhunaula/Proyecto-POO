package control;

import gui.FrmFormulario;
import gui.IFrmCrearFormulario;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author kevin zhunaula-
 */
public class FrmFormularioListener implements ActionListener {

    private FrmFormulario frmFormulario;
    IFrmCrearFormulario ifrmCrearFormulario;

    public FrmFormularioListener(FrmFormulario frmFormulario) {
        this.frmFormulario = frmFormulario;
        ifrmCrearFormulario = new IFrmCrearFormulario();
        addListeners();
    }

    private void addListeners() {
        //Escuchadores de la clase bienvenida Formulario
        frmFormulario.getBtnCrear().addActionListener(this);
        frmFormulario.getBtnMostrar().addActionListener(this);
        frmFormulario.getBtnSalir().addActionListener(this);

        //Escuchadores de la clase que crea el formulario
        ifrmCrearFormulario.getBtnGuardar().addActionListener(this);
        ifrmCrearFormulario.getBtnEliminar().addActionListener(this);
        ifrmCrearFormulario.getBtnAddOpcion().addActionListener(this);
        ifrmCrearFormulario.getBtnAniadir().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frmFormulario.getBtnCrear()) {
            mostrarIFrmCrearFormulario();
        } else if (e.getSource() == frmFormulario.getBtnSalir()) {
            System.exit(0);
        } else if(e.getSource() == ifrmCrearFormulario.getBtnAniadir()) {
            
        }
    }
    
    private void mostrarIFrmCrearFormulario() {
        frmFormulario.getDesktopPane().add(ifrmCrearFormulario);
        ifrmCrearFormulario.setVisible(true);
    }
}
