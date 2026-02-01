import java.util.*;
public class Ejercito {
    private List<Personaje> miembros;
    private String nombreEjercito;
    private int fuerzaEj;
    private String bando;

    public Ejercito(String b, String nombreEjercito){ 
        this.miembros = new ArrayList<>();
        this.nombreEjercito = nombreEjercito;
        this.fuerzaEj = 0; 
        this.bando = b; 
    }

    public int getFuerzaEj(){ 
        return fuerzaEj;
    }

    public String getNombre(){
        return this.nombreEjercito;
    }

    public String getBando(){
        return this.bando;
    }

    public List<Personaje> getMiembros(){
        return  this.miembros;
    }

    public void reclutarMiembro(Personaje p){ 
        if(p.getBando().equals(this.bando)){
            boolean cond=true; 
            for(Personaje m: miembros){
                if(p==m){
                    cond = false;
                }
            }
            if(cond){
                miembros.add(p);
                System.out.println("Se recluto a "+p.getNombre());
                this.fuerzaEj += p.getFuerza();
            }
            else{
                System.out.println(p.getNombre() + " ya se encuentra en el ejercito");
            }

        }
        else{
            System.out.println("Tienes que agregar personajes del bando " + this.bando);
        }

    }

    public void expulsarMiembro(Personaje p){
        boolean cond=false; 
            for(Personaje m: miembros){
                if(p==m){
                    cond = true;
                }
            }
            if(cond){
                miembros.remove(p);
                fuerzaEj -= p.getFuerza();
            }

    }
}