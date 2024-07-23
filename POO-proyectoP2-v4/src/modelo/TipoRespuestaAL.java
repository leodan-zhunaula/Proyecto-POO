package modelo;

/**
 *
 * @author adrian lazo 
 */
public class TipoRespuestaAL {
    private String tipoRespuesta;
    
    public TipoRespuestaAL() {}
    public TipoRespuestaAL(String tipoRespuesta) {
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
