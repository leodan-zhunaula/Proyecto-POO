package modelo;

/**
 *
 * @author adrian lazo 
 */
public class TipoRespuesta {
    private String tipoRespuesta;
    
    public TipoRespuesta() {}
    public TipoRespuesta(String tipoRespuesta) {
        this.tipoRespuesta = tipoRespuesta;
    }

    public String getTipoRespuesta() {
        return tipoRespuesta;
    }

    public void setTipoRespuesta(String tipoRespuesta) {
        this.tipoRespuesta = tipoRespuesta;
    }

    @Override
    public String toString() {
        return "TipoRespuesta{" + "tipoRespuesta=" + tipoRespuesta + '}';
    }
}
