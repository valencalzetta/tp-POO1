
import java.time.LocalTime;
public class Reparacion {
    protected LocalTime fecha;
    protected Parte parteArreglada;

    public Reparacion(LocalTime fecha, Parte parteArreglada){
        this.fecha=fecha;
        this.parteArreglada=parteArreglada;
    }

    public LocalTime getFecha(){
        return fecha;
    }
    public Parte getParteArreglada(){
        return parteArreglada;
    }
    
}
