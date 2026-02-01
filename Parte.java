
public class Parte {
    protected String nombrePieza;
    protected String descripcion;

    public Parte(String nomPieza, String desc){
        this.nombrePieza= nomPieza;
        this.descripcion= desc;
    }

    public String getNombrePieza(){
        return nombrePieza;
    }
    public String getDescripcion(){
        return descripcion;
    }
}
