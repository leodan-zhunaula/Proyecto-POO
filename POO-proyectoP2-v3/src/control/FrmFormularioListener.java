package control;

import gui.FrmFormulario;
import gui.IFrmCrearFormulario;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author kevin zhunaula-
 */
public class FrmFormularioListener implements ActionListener {

    private int idP = 0;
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
        ifrmCrearFormulario.getBtnAgregarPrg().addActionListener(this);
        ifrmCrearFormulario.getBtnEditar().addActionListener(this);
        ifrmCrearFormulario.getBtnEliminar().addActionListener(this);
        ifrmCrearFormulario.getBtnAddOpcion().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frmFormulario.getBtnCrear()) {
            mostrarIFrmCrearFormulario();
        } else if (e.getSource() == frmFormulario.getBtnSalir()) {
            System.exit(0);
        } else if (e.getSource() == ifrmCrearFormulario.getBtnAgregarPrg()) { //Añadir preguntantas a la tablas
            if (!ifrmCrearFormulario.getTxtEnunciado().getText().isEmpty()) { //verifica si el enunciado esta vacio
                idP++; //Aumentando indice
                String pregunta = ifrmCrearFormulario.getTxtEnunciado().getText(); //Guardando la pregunta ingresada en el Enunciado
                String tpRespuesta = (String) ifrmCrearFormulario.getCbTipoPregunta().getSelectedItem();
                ifrmCrearFormulario.getTxtEnunciado().setText("");  //Restableciendo a vacio el Enunciado
                //Agrengando la pregunta a la tabla
                ifrmCrearFormulario.getMtPrg().addRow(new Object[]{idP, pregunta, tpRespuesta});
            }else {
                JOptionPane.showMessageDialog(ifrmCrearFormulario,"Ingrese una pregunta");
            }
        } else if (e.getSource() == ifrmCrearFormulario.getBtnEliminar()) {
            
            
            idP--;
            //ifrmCrearFormulario.getMtPrg().addRow(new Object [] {idP});
            ifrmCrearFormulario.getMtPrg().removeRow(ifrmCrearFormulario.getTablaPrg().getSelectedRow()); //eliminar pregunta de la fila
        }
    }

    private void mostrarIFrmCrearFormulario() {
        frmFormulario.getDesktopPane().add(ifrmCrearFormulario);
        ifrmCrearFormulario.setVisible(true);
    }

    private Object[] crearPregunta(String enunciado, String tipoRespuesta) {
        idP++; //Aumentando indice
        enunciado = ifrmCrearFormulario.getTxtEnunciado().getText();
        tipoRespuesta = (String) ifrmCrearFormulario.getCbTipoPregunta().getSelectedItem();
        Object[] Pregunta = {idP, enunciado, tipoRespuesta};

        return Pregunta;
    }
}
