package modelo;

import java.awt.List;

/**
 *
 * @author adrian lazo 
 */
public class TipoPreguntaee {
    private int id;
    private String pregunta;
    private TipoRespuesta oTipoRespuesta;
    public TipoPreguntaee() {
    }

    public TipoPreguntaee(int id, String pregunta) {
        this.id = id;
        this.pregunta = pregunta;
    }

    public TipoPreguntaee(int id, String pregunta, TipoRespuesta oTipoRespuesta) {
        this.id = id;
        this.pregunta = pregunta;
        this.oTipoRespuesta = oTipoRespuesta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    @Override
    public String toString() {
        return "Pregunta{" + "id=" + id + ", pregunta=" + pregunta + '}';
    }
    
}
