package control;

import gui.FrmFormulario;
import gui.IFrmCrearFormulario;
import gui.IFrmMostrarFormulario;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.BaseDatos;

/**
 *
 * @author kevin zhunaula-
 */
public class FrmFormularioListener implements ActionListener {

    private int idP = 0;
    private FrmFormulario frmForm;
    private IFrmCrearFormulario ifrmCrearForm;
    private IFrmMostrarFormulario ifrmShowForm;
    BaseDatos datos;

    private String pregunta;
    private String tpRespuesta;
    private String opcionRespuesta;

    public FrmFormularioListener(FrmFormulario frmFormulario) {
        this.frmForm = frmFormulario;
        ifrmCrearForm = new IFrmCrearFormulario();
        datos = new BaseDatos();
        addListeners();
    }

    private void addListeners() {
        //Escuchadores de la clase bienvenida Formulario
        frmForm.getBtnCrear().addActionListener(this);
        frmForm.getBtnMostrar().addActionListener(this);
        frmForm.getBtnSalir().addActionListener(this);

        //Escuchadores de la clase que crea el formulario
        ifrmCrearForm.getBtnGuardar().addActionListener(this);
        ifrmCrearForm.getBtnAgregarPrg().addActionListener(this);
        ifrmCrearForm.getBtnEditar().addActionListener(this);
        ifrmCrearForm.getBtnEliminar().addActionListener(this);
        ifrmCrearForm.getBtnAddOpcion().addActionListener(this);

        ifrmCrearForm.getCbTipoPregunta().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frmForm.getBtnCrear()) {
            mostrarIFrmCrearFormulario();
        } else if (e.getSource() == frmForm.getBtnSalir()) {
            System.exit(0);

        } else if (e.getSource() == ifrmCrearForm.getBtnAgregarPrg()) { //Añadir preguntantas a la tablas
            if (!ifrmCrearForm.getTxtEnunciado().getText().isEmpty()) { //verifica si el enunciado esta vacio
                idP++; //Aumentando indice
                pregunta = ifrmCrearForm.getTxtEnunciado().getText(); //Guardando la pregunta ingresada en el Enunciado
                tpRespuesta = (String) ifrmCrearForm.getCbTipoPregunta().getSelectedItem();
                ifrmCrearForm.getTxtEnunciado().setText("");  //Restableciendo a vacio el Enunciado
                //Agrengando la pregunta a la tabla
                ifrmCrearForm.getMtPrg().addRow(new Object[]{idP, pregunta, tpRespuesta});
                //Almacenando pregunta
                datos.armarPreguntaDescriptiva(tpRespuesta, pregunta);
            } else {
                JOptionPane.showMessageDialog(ifrmCrearForm, "Ingrese una pregunta");
            }
        } else if (e.getSource() == ifrmCrearForm.getBtnEliminar()) {
            if (ifrmCrearForm.getTablaPrg().getSelectedRow() != -1) {
                ifrmCrearForm.getMtPrg().removeRow(ifrmCrearForm.getTablaPrg().getSelectedRow()); //eliminar pregunta de la filas
                //Eliminando Pregunta
                datos.getPreguntas().remove(ifrmCrearForm.getTablaPrg().getSelectedRow());
                idP--;
            } else if (ifrmCrearForm.getTblOpciones().getSelectedRow() != -1) {
                ifrmCrearForm.getMtAnswer().removeRow(ifrmCrearForm.getTblOpciones().getSelectedRow());
            } else {
                JOptionPane.showMessageDialog(ifrmCrearForm, "Debe seleccionar una fila");
            }
            //ifrmCrearFormulario.getMtPrg().addRow(new Object [] {idP});
        } else if (e.getSource() == ifrmCrearForm.getCbTipoPregunta()) {
            tpRespuesta = (String) ifrmCrearForm.getCbTipoPregunta().getSelectedItem();
            if (tpRespuesta.equals(ifrmCrearForm.getOpcionesR()[2]) || tpRespuesta.equals(ifrmCrearForm.getOpcionesR()[3])) {
                ifrmCrearForm.inputOpciones();
                //System.out.println("OpcionesR: " + Arrays.toString(ifrmCrearForm.getOpcionesR()));
            } else {
                //Elimina el panel y la tabla de opciones si selecciona en el combox una opcion de respuesta diferente de "Seleccion" y "Escala"
                Component[] cantComponentes = ifrmCrearForm.getPnlContenedorPg().getComponents();

                if (cantComponentes.length > 4) { //Eliminar la tabla y la caja de ingresar opciones
                    for (int i = 0; i < 2; i++) {
                        //sSystem.out.println("indice: "+i);
                        Component ultComponente = cantComponentes[cantComponentes.length - 1 - i];
                        ifrmCrearForm.getPnlContenedorPg().remove(ultComponente);
                    }
                }
            }
            //Revalida los componentes del panel contenedor 
            ifrmCrearForm.getPnlContenedorPg().revalidate();
            ifrmCrearForm.getPnlContenedorPg().repaint();

        } else if (e.getSource() == ifrmCrearForm.getBtnAddOpcion()) {
            if (!ifrmCrearForm.getTxtOpcion().getText().isEmpty()) {
                opcionRespuesta = ifrmCrearForm.getTxtOpcion().getText();
                ifrmCrearForm.getMtAnswer().addRow(new Object[]{opcionRespuesta});
            } else {
                JOptionPane.showMessageDialog(ifrmCrearForm, "Ingrese una opcion");
            }
        } else if (e.getSource() == ifrmCrearForm.getBtnGuardar()) {
            if (!(ifrmCrearForm.getTablaPrg().getRowCount() == 0)) {
                JOptionPane.showMessageDialog(ifrmCrearForm, "¡Se ha guardado con EXITO su formulario!");
                ifrmShowForm = new IFrmMostrarFormulario(datos.getPreguntas());
            } else {
                JOptionPane.showMessageDialog(ifrmCrearForm, "Se necesita almenos 1 pregunta para Guardar el Formulario");
            } 
            
        } else if (e.getSource() == frmForm.getBtnMostrar()) {
            if (ifrmShowForm != null) { // Verifiaca si mostrarFormulario esta inicializado
                ifrmShowForm.mostrarForm(frmForm);
            } else {
                JOptionPane.showMessageDialog(frmForm, "No hay un formulario para mostrar. Guarde un formulario primero.");
            }
        }

    }

    private void mostrarIFrmCrearFormulario() {
        frmForm.getDesktopPane().add(ifrmCrearForm);
        ifrmCrearForm.setVisible(true);
    }

}
