/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 *
 * @author kevin zhunaula 21:45 horas
 * @since 22 de julio de 2024
 */
public class IFrmMostrarFormulario extends JInternalFrame {

    private JPanel contentPane;
    private JPanel contentPreguntas;
    private JScrollPane scrollPane;
    private ArrayList<JPanel> preguntasF;

    public IFrmMostrarFormulario(ArrayList<JPanel> preguntasF) {
        super("Formulario Final");
        this.preguntasF = preguntasF;

        initComponents();
    }

    private void initComponents() {
        setSize(400, 300);
        setTitle("Crear Formulario");
        setMaximizable(true);
        setResizable(true);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);

        //Panel que contendra las preguntas
        contentPreguntas = new JPanel();
        contentPreguntas.setLayout(new BoxLayout(contentPreguntas, BoxLayout.Y_AXIS));

        //ScrollPane para navegar en el formulario
        scrollPane = new JScrollPane(contentPreguntas);
        contentPane.add(scrollPane, BorderLayout.CENTER);
        
        for (JPanel p : preguntasF) {
            contentPreguntas.add(p);
        }
        contentPreguntas.revalidate(); // Actualiza el diseño del contenedor
        contentPreguntas.repaint();    // Redibuja el contenedor
    }

    public void mostrarForm(FrmFormulario frmForm) {
        frmForm.getDesktopPane().add(this);
        this.setVisible(true);
        
        frmForm.getDesktopPane().revalidate(); // Actualizar el diseño del DesktopPane
        frmForm.getDesktopPane().repaint();    // Redibujar el DesktopPane
    }


}
