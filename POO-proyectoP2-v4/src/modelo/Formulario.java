package modelo;

import java.util.List;

/**
 *
 * @author adrian lazo 
 */
public class Formulario {
    private int id;
    private String titulo;
    private String descripcion;
    private List<TipoPreguntaeeAL> lstPregunta;
    public Formulario() {} 
    public Formulario(int id, String titulo, String descripcion) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }
    public Formulario(int id, String titulo, String descripcion, List<TipoPreguntaeeAL> lstPregunta) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.lstPregunta = lstPregunta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<TipoPreguntaeeAL> getLstPregunta() {
        return lstPregunta;
    }

    public void setLstPregunta(List<TipoPreguntaeeAL> lstPregunta) {
        this.lstPregunta = lstPregunta;
    }

    @Override
    public String toString() {
        return "Formulario{" + "id=" + id + ", titulo=" + titulo + ", descripcion=" + descripcion + ", lstPregunta=" + lstPregunta + '}';
    }
}
