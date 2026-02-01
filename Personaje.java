import java.util.*;
public abstract class Personaje {
    private String nombre, bando, posicion;
    private int id, fuerza;
    private boolean estado;
    private double vidaActual;
   


    public Personaje(String nom, String bando, int fuerza,String posicion){
        this.nombre = nom;        
        this.bando = bando;
        this.fuerza = fuerza;
        this.vidaActual=100;
        this.posicion=posicion;
        this.estado=true;
    }

    public void recibirDanio(int cantidadDeDanio, Personaje personajeDaniado){
        if(vidaActual-cantidadDeDanio<=0){
            this.vidaActual=0;
            this.estado=false;
            if(personajeDaniado instanceof Jedi){
                ((Jedi)personajeDaniado).borrarTodosAprendices();
                ((Jedi)personajeDaniado).borrarTodosDroides();
            }
            else if(personajeDaniado instanceof Sith){
                ((Sith)personajeDaniado).borrarTodosAprendices();
                ((Sith)personajeDaniado).borrarTodosDroides();
            }
            System.out.println("El personaje "+personajeDaniado.getNombre()+" ha muerto, solo un jedi podra resucitarlo.");
        }
        else{
            this.vidaActual=(vidaActual-cantidadDeDanio);
        }
    }
    public void atacar(Personaje personajeAAtacar) {
        if (!bando.equals(personajeAAtacar.getBando())) { 
            if (personajeAAtacar instanceof Sith && ((Sith) personajeAAtacar).getInmortalidad()) {
                System.out.println("No puedes herir al Sith ya que realizó el ritual de inmortalidad. Solo un Jedi podrá hacer un ritual poderoso para herirlo.");
            } else {
                if (personajeAAtacar.getFuerza() > 50) {
                    personajeAAtacar.recibirDanio(10, personajeAAtacar);
                } else {
                    personajeAAtacar.recibirDanio(15, personajeAAtacar);
                }
    
                System.out.println("El personaje " + personajeAAtacar.getNombre() + " ha sido dañado, su porcentaje de vida actual es: " + personajeAAtacar.getVidaActual());
            }
    
            if (personajeAAtacar instanceof Droide) {
                Droide miDroide = (Droide) personajeAAtacar;
                int i = 1;
                System.out.println("¿Qué parte del droide deseas romper?");
                for (Parte p : miDroide.getPartesIntactas()) {
                    System.out.println(i + ". " + p.getNombrePieza());
                    i++;
                }
    
                int resp = 0;
                Scanner stdin = new Scanner(System.in);
    
                while (resp == 0 || resp > miDroide.getPartesIntactas().size()) {
                    try {
                        System.out.println("Elija un número de la lista: ");
                        resp = stdin.nextInt();
    
                        
                        if (resp <= 0 || resp > miDroide.getPartesIntactas().size()) {
                            System.out.println("Número fuera de rango. Por favor, elija un número válido.");
                            resp = 0; 
                        }
                    } catch (Exception e) {
                        System.err.println("Ingrese un dato válido.");
                        stdin.nextLine(); 
                        resp = 0; 
                    }
                }
    
                miDroide.romperPieza(miDroide.getPartesIntactas().get(resp - 1), this);
            }
        } else {
            System.out.println("El personaje al que quieres atacar es de tu mismo bando, no lo puedes atacar. Ataca a alguien del otro bando.");
        }
    }
    
    

    public abstract void mostrarInfo();

    public double getVidaActual(){
        return vidaActual;
    }
    public String getBando(){
        return bando;
    }
    public String getNombre(){
        return nombre;
    }
    
    public int getFuerza(){
        return fuerza;
    }

    public String getPosicion(){
        return posicion;
    }
   
    public void setVidaActual(double cambio){
        if(vidaActual+cambio>=100){
            this.vidaActual=100;
        }
        else if (vidaActual+cambio<=0){
            this.vidaActual=0;
            setEstado(false);
            System.out.println("La vida actual del personaje llego a 0, el personaje ha muerto. Puedes pedirle a un Jedi que lo reviva.");
        }
        
        else{
            this.vidaActual+=cambio;
        }
    }

    public void setEstado(boolean cambio){
        this.estado=cambio;
    }

    public boolean getEstado(){
        return this.estado;
    }

    public void setPosicion(String newPos){
        this.posicion=newPos;
    }
    
    public void setFuerza(int cambioF){
        this.fuerza+=cambioF;
    }

    public void setNombre(String nom){
        this.nombre = nom;
    }
   
    public void setBando(String bando){
        this.bando = bando;
    }

}
