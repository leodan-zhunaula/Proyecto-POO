package modelo;

import java.awt.List;

/**
 *
 * @author adrian lazo 
 */
public class TipoPreguntaeeAL {
    private int id;
    private String pregunta;
    private TipoRespuestaAL oTipoRespuesta;
    public TipoPreguntaeeAL() {
    }

    public TipoPreguntaeeAL(int id, String pregunta) {
        this.id = id;
        this.pregunta = pregunta;
    }

    public TipoPreguntaeeAL(int id, String pregunta, TipoRespuestaAL oTipoRespuesta) {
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
