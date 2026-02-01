public class Habilidad {
    protected String nombre, descripcion;
    protected int aumentoFuerza;


    public Habilidad(String nombre, String descripcion, int aumentoFuerza){
        this.nombre=nombre;
        this.descripcion=descripcion;
        this.aumentoFuerza=aumentoFuerza;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public String getNombre(){
        return nombre;
    }
    public int getAumentoFuerza(){
        return aumentoFuerza;
    }
}
