/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import gui.IFrmCrearFormulario;
import gui.IFrmMostrarFormulario;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author kevin zhunaula - 20:42 horas
 * @since 22 de julio 2024
 */
public class BaseDatos {

    private IFrmCrearFormulario ifrmC;
    private IFrmMostrarFormulario ifrmShowF;
    private JPanel pnlPregunta;
    private ArrayList<JPanel> preguntas;
    private JLabel lblPregunta;
    private String[] listaRespuesta;

   
    public BaseDatos() {
        IFrmCrearFormulario ifrmC = new IFrmCrearFormulario();
        //ifrmShowF = new IFrmMostrarFormulario(this.getPreguntas());
        listaRespuesta = ifrmC.getOpcionesR();
        preguntas = new ArrayList<>();
    }

    public void armarPreguntaDescriptiva(String tpRespuesta, String pregunta) {
        pnlPregunta = new JPanel();
        pnlPregunta.setLayout(new BoxLayout(pnlPregunta, BoxLayout.Y_AXIS));
        lblPregunta = new JLabel(pregunta);
        pnlPregunta.add(lblPregunta);
        //Pregunta descriptiva Corta
        if (tpRespuesta.equals(listaRespuesta[0])) {
            JTextField txtInputCorto = new JTextField();
            pnlPregunta.add(txtInputCorto);
        }else if(tpRespuesta.equals(listaRespuesta[1])) {
            JTextArea txtInputLargo = new JTextArea();
            pnlPregunta.add(txtInputLargo);
        }
        preguntas.add(pnlPregunta);
    }

    //Getter y Setters
    public ArrayList<JPanel> getPreguntas() {
        return preguntas;
    }

    public void setPreguntas(ArrayList<JPanel> preguntas) {
        this.preguntas = preguntas;
    }  
}
