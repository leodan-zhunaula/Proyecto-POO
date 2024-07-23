package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import static javax.swing.WindowConstants.HIDE_ON_CLOSE;
import javax.swing.table.DefaultTableModel;

/**
 * Esta clase crea la interfaz para crear el formulario
 *
 * @author kevin zh 18 de julio - 18:50 horas
 */
public class IFrmCrearFormulario extends JInternalFrame {

    private JPanel contentPane;
    private JPanel pnlContenedorPg;
    private JPanel pnlNorte;
    private JPanel pnlCentro;
    private JPanel pnlSur;
    private JLabel lblEnunciado;
    private JLabel lblTipoRespuesta;
    private JTextField txtEnunciado;
    private JTextField txtOpcion;
    private JButton btnAddOpcion;
    private JButton btnGuardar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnAgregarPrg;
    private JComboBox<String> cbTipoPregunta;
    private JScrollPane scrollPane;
    private JTable tablaPrg;
    private JTable tblOpciones;
    private String[] ids;
    private String[] opcionesR;
    DefaultTableModel mtPrg;
    DefaultTableModel mtAnswer;

    public IFrmCrearFormulario() {

        initComponentsFormulario();
    }

    public void initComponentsFormulario() {
        setSize(430, 560);
        setTitle("Crear Formulario");
        setMaximizable(true);
        setResizable(true);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);

        //Paneles y etiquetas
        pnlNorte = new JPanel(new BorderLayout());
        pnlCentro = new JPanel();
        pnlCentro.setLayout(new BoxLayout(pnlCentro, BoxLayout.Y_AXIS));
        pnlSur = new JPanel();
        pnlContenedorPg = new JPanel(new GridLayout(3, 2));

        lblEnunciado = new JLabel("Enunciado: ");
        txtEnunciado = new JTextField();
        lblTipoRespuesta = new JLabel("Tipo de Respuesta: ");

        //Botones 
        btnAgregarPrg = new JButton("Agregar");
        btnGuardar = new JButton("Guardar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnAddOpcion = new JButton("+");

        //Agregando los tipos de pregunta
        opcionesR = new String[]{"Descriptivo Corto", "Descriptivo Largo", "Seleccion", "Escala numerica"};
        cbTipoPregunta = new JComboBox<>(opcionesR);

        //Agregando los paneles con las opciones de entrada de texto
        pnlContenedorPg.add(lblEnunciado);
        pnlContenedorPg.add(txtEnunciado);
        pnlContenedorPg.add(lblTipoRespuesta);
        pnlContenedorPg.add(cbTipoPregunta); //agregando las opciones al panel del input formulario

        pnlCentro.add(pnlContenedorPg, BorderLayout.CENTER);
        pnlSur.add(btnGuardar);
        pnlSur.add(btnAgregarPrg);
        pnlSur.add(btnEditar);
        pnlSur.add(btnEliminar);

        //Agregando los paneles al contentPane 
        contentPane.add(pnlNorte, BorderLayout.NORTH);
        contentPane.add(pnlCentro, BorderLayout.CENTER);
        contentPane.add(pnlSur, BorderLayout.SOUTH);

        //Creando una tabla vacia
        mtPrg = new DefaultTableModel();
        //Agregando los indices a las columnas
        ids = new String[]{"N°", "Pregunta", "Tipo de respuesta"};
        mtPrg.setColumnIdentifiers(ids);
        tablaPrg = new JTable(mtPrg); //Inicializando tabla
        tablaPrg.getTableHeader().setReorderingAllowed(false); // Desactiva el reordenamiento de columnas

        //Ajustando el ancho de la columna "N°" 
        tablaPrg.getColumnModel().getColumn(0).setPreferredWidth(50);
        tablaPrg.getColumnModel().getColumn(0).setMaxWidth(50);
        tablaPrg.getColumnModel().getColumn(0).setMinWidth(50);

        //Ajustando el ancho de la columna "Tipo de Respuesta"
        tablaPrg.getColumnModel().getColumn(2).setPreferredWidth(180);
        tablaPrg.getColumnModel().getColumn(2).setMaxWidth(180);
        tablaPrg.getColumnModel().getColumn(2).setMinWidth(180);

        //Agregando un ScrollPane     
        scrollPane = new JScrollPane(tablaPrg); //añadir la tabla a un ScrollPane
        scrollPane.setPreferredSize(new Dimension(480, 250));
        pnlNorte.add(scrollPane, BorderLayout.CENTER);

    }

    /**
     * Este metodo crea un panel que contiene la la caja de texto y las opciones, ademas tiene una pequeña tabla donde se muestran las opciones creadas
     *
     *
     */
    public void inputOpciones() {
        int cantPanl = pnlContenedorPg.getComponents().length;
        System.out.println("Cantidad de componentes: "+cantPanl);
        if (pnlContenedorPg.getComponentCount()>3 && !(pnlContenedorPg.getComponent(pnlContenedorPg.getComponentCount() - 1) instanceof JPanel)) {
            JLabel lblOpcion = new JLabel("Opcion de respuesta: ");
            JPanel pnlOpciones = new JPanel(new GridLayout(1, 2)); //panel para ingresar opciones
            JPanel pnlCajaBtn = new JPanel(new FlowLayout(FlowLayout.LEFT));
            txtOpcion = new JTextField();
            txtOpcion.setPreferredSize(new Dimension(150, 30));

            //Agregando los componentes a la caja 
            pnlCajaBtn.add(lblOpcion);
            pnlCajaBtn.add(txtOpcion);
            pnlCajaBtn.add(btnAddOpcion);

            //Creando tabla de opciones 
            mtAnswer = new DefaultTableModel();
            String[] nombreTabla = {"Opciones"};
            mtAnswer.setNumRows(1);
            mtAnswer.setColumnIdentifiers(nombreTabla);
            tblOpciones = new JTable(mtAnswer);
            tblOpciones.getTableHeader().setReorderingAllowed(false);

            // Ajustar el ancho de la columna "Opciones"
            tblOpciones.getColumnModel().getColumn(0).setPreferredWidth(250);
            tblOpciones.getColumnModel().getColumn(0).setMaxWidth(250);
            tblOpciones.getColumnModel().getColumn(0).setMinWidth(250);

            //Agregando un ScrollPane     
            JScrollPane scrollPaneOp = new JScrollPane(tblOpciones); //añadir la tabla a un ScrollPane
            scrollPaneOp.setPreferredSize(new Dimension(220, 70));
            JPanel pnlTablaOp = new JPanel();
            pnlTablaOp.add(scrollPaneOp);
            //Agregando la caja y la tabla al panel de opciones
            pnlOpciones.add(pnlCajaBtn);
            pnlContenedorPg.add(pnlOpciones);
            pnlContenedorPg.add(pnlTablaOp);
        }
    }

    //getters y setters
    public JButton getBtnAgregarPrg() {
        return btnAgregarPrg;
    }

    public void setBtnAgregarPrg(JButton btnAgregarPrg) {
        this.btnAgregarPrg = btnAgregarPrg;
    }

    public JTextField getTxtEnunciado() {
        return txtEnunciado;
    }

    public void setTxtEnunciado(JTextField txtEnunciado) {
        this.txtEnunciado = txtEnunciado;
    }

    public JTextField getTxtOpcion() {
        return txtOpcion;
    }

    public void setTxtOpcion(JTextField txtOpcion) {
        this.txtOpcion = txtOpcion;
    }

    public JButton getBtnAddOpcion() {
        return btnAddOpcion;
    }

    public void setBtnAddOpcion(JButton btnAddOpcion) {
        this.btnAddOpcion = btnAddOpcion;
    }

    public JButton getBtnGuardar() {
        return btnGuardar;
    }

    public void setBtnGuardar(JButton btnGuardar) {
        this.btnGuardar = btnGuardar;
    }

    public JButton getBtnEliminar() {
        return btnEliminar;
    }

    public void setBtnEliminar(JButton btnEliminar) {
        this.btnEliminar = btnEliminar;
    }

    public JButton getBtnEditar() {
        return btnEditar;
    }

    public void setBtnEditar(JButton btnEditar) {
        this.btnEditar = btnEditar;
    }

    public JTable getTablaPrg() {
        return tablaPrg;
    }

    public void setTablaPrg(JTable tablaPrg) {
        this.tablaPrg = tablaPrg;
    }

    public JTable getTblOpciones() {
        return tblOpciones;
    }

    public void setTblOpciones(JTable tblOpciones) {
        this.tblOpciones = tblOpciones;
    }

    public DefaultTableModel getMtPrg() {
        return mtPrg;
    }

    public void setMtPrg(DefaultTableModel mtPrg) {
        this.mtPrg = mtPrg;
    }

    public DefaultTableModel getMtAnswer() {
        return mtAnswer;
    }

    public void setMtAnswer(DefaultTableModel mtAnswer) {
        this.mtAnswer = mtAnswer;
    }

    public JComboBox<String> getCbTipoPregunta() {
        return cbTipoPregunta;
    }

    public void setCbTipoPregunta(JComboBox<String> cbTipoPregunta) {
        this.cbTipoPregunta = cbTipoPregunta;
    }

    public String[] getIds() {
        return ids;
    }

    public void setIds(String[] ids) {
        this.ids = ids;
    }

    public String[] getOpcionesR() {
        return opcionesR;
    }

    public void setOpcionesR(String[] opcionesR) {
        this.opcionesR = opcionesR;
    }

    public JPanel getPnlContenedorPg() {
        return pnlContenedorPg;
    }

    public void setPnlContenedorPg(JPanel pnlContenedorPg) {
        this.pnlContenedorPg = pnlContenedorPg;
    }

}
