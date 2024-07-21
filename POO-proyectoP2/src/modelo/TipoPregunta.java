package modelo;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author kevin 18 de julio - 18:00 horas
 */
public class TipoPregunta {
    private JPanel pnlContenedorPg;
    private JLabel lblEnunciado;
    private JLabel lblTipoRespuesta;
    private JComboBox cbTipoPregunta;
    private JTextField txtEnunciado;

    public TipoPregunta() {
        pnlContenedorPg = new JPanel(new GridLayout(1,2)); //Panel que contiene el input de Q&A
        //pnlContenedorPg.setBackground(Color.green);

    }

    /**
     * Este método crea las preguntas para el formulario
     *
     * @return pnlContenedorPg Panel que contiene el input Q&A
     */
    public JPanel crearPreguntaDescriptiva(){
        lblEnunciado = new JLabel("Enunciado: ");
        txtEnunciado = new JTextField();
        lblTipoRespuesta = new JLabel("Tipo de Respuesta: "); 
        pnlContenedorPg.add(lblEnunciado);
        pnlContenedorPg.add(txtEnunciado);
        pnlContenedorPg.add(lblTipoRespuesta);
        tipoDePregunta();
        return pnlContenedorPg;
    }
    
    public JPanel crearPreguntaDeSeleccion() {
        /*añadir un if que reciba un parametro de tipo action, donde si seleciona el usuario
        una pregunta de escala o de tipo numerica, se ejecuta el codigo de abajo
        */
        pnlContenedorPg.add(inputOpciones());
        
        //los enunciados ingresado en los JText deben ser enviados a la clase ArmarPregunta
 
        
        return pnlContenedorPg;  
    }

    /**
     * El método contiene una lista desplegable de tipos de respuesta
     *
     */
    private void tipoDePregunta() {
        String[] opcionesR = {"1. Texto Corto", "2. Texto Largo", "3. Escala", "4. Numerica"};
        cbTipoPregunta = new JComboBox(opcionesR);
        pnlContenedorPg.add(cbTipoPregunta); //agregando las opciones al panel del input formulario
    }

    private JPanel inputOpciones() {
        JLabel lblOpcion = new JLabel("Opcion de respuesta: ");
        JPanel pnlOpciones = new JPanel(new GridLayout(1,2)); //panel para ingresar opciones
        JPanel pnlCajaBtn = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAdd = new JButton("+");
        JTextField txtCorto = new JTextField();
        
        pnlCajaBtn.add(lblOpcion);
        pnlCajaBtn.add(txtCorto);
        pnlCajaBtn.add(btnAdd);
        
        //Creando tabla de opciones 
        DefaultTableModel mtAnswer = new DefaultTableModel();
        String [] nombreTabla = {"Opciones"};
        mtAnswer.setNumRows(1);
        mtAnswer.setColumnIdentifiers(nombreTabla);
        JTable tblOpciones = new JTable(mtAnswer);
        
        // Ajustar el ancho de la columna "Opciones"
        tblOpciones.getColumnModel().getColumn(0).setPreferredWidth(220);
        tblOpciones.getColumnModel().getColumn(0).setMaxWidth(220);
        tblOpciones.getColumnModel().getColumn(0).setMinWidth(220);
        
        //Agregando un ScrollPane     
        JScrollPane scrollPaneOp = new JScrollPane(tblOpciones); //añadir la tabla a un ScrollPane
        scrollPaneOp.setPreferredSize(new Dimension(220, 100));
        JPanel pnlTablaOp = new JPanel();
        pnlTablaOp.add(scrollPaneOp);
        
        txtCorto.setPreferredSize(new Dimension(150, 30));
        
        pnlOpciones.add(pnlCajaBtn);
        pnlOpciones.add(pnlTablaOp);
        pnlOpciones.setBackground(Color.GRAY);
        
        return pnlOpciones;
    }

}
