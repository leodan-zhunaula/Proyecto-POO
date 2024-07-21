package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 *
 * @author kevin zhunaula - 19 de julio - 19:33 horas
 */
public class FrmFormulario extends JFrame {

    private JDesktopPane desktopPane;
    private JPanel contentPane;
    private JPanel pnlSur;
    private JLabel lblFondo;
    //private JLabel lblIcono;
    private JButton btnCrear;
    private JButton btnMostrar;
    private JButton btnSalir;

    public FrmFormulario() {
        initComponents();
    }

    public void initComponents() {
        setSize(900, 700);
        setTitle("Crear Formulario");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);

        // Agregando Fondo
        lblFondo = new JLabel(new ImageIcon("fondo.png"));
        lblFondo.setLayout(new BorderLayout()); // Permitir añadir componentes al JLabel
        //contentPane.add(lblFondo, BorderLayout.CENTER);

        pnlSur = new JPanel();
        pnlSur.setBackground(Color.black);

        btnCrear = new JButton("Crear Formulario");
        btnMostrar = new JButton("Mostrar Formularios");
        btnSalir = new JButton("Salir");

        pnlSur.add(btnCrear);
        pnlSur.add(btnMostrar);
        pnlSur.add(btnSalir);

        contentPane.add(pnlSur, BorderLayout.SOUTH);

        //Agregando el desktopPane
        desktopPane = new JDesktopPane();
        contentPane.add(desktopPane, BorderLayout.CENTER);
        
        
    }

    public void mostrarIFrmCrearFormulario() {
        IFrmCrearFormulario ifrmCrearForm = new IFrmCrearFormulario();
        desktopPane.add(ifrmCrearForm);
        ifrmCrearForm.setVisible(true);
    }

    //Getters and Setters
    public JButton getBtnCrear() {
        return btnCrear;
    }

    public void setBtnCrear(JButton btnCrear) {
        this.btnCrear = btnCrear;
    }

    public JDesktopPane getDesktopPane() {
        return desktopPane;
    }

    public void setDesktopPane(JDesktopPane desktopPane) {
        this.desktopPane = desktopPane;
    }

    public JButton getBtnMostrar() {
        return btnMostrar;
    }

    public void setBtnMostrar(JButton btnMostrar) {
        this.btnMostrar = btnMostrar;
    }

    public JButton getBtnSalir() {
        return btnSalir;
    }

    public void setBtnSalir(JButton btnSalir) {
        this.btnSalir = btnSalir;
    }

}
