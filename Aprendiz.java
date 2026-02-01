import java.util.*;

public class Aprendiz extends Personaje implements IEntrenamiento, IManejoNave {
    private int nivelDeManejoNave, lealtadAlMaestro;
    private Personaje maestro;
    private List<Habilidad> habilidades;

    public Aprendiz(String nom,String bando,int fuerza, String posicion, int nivelDeManejoNave, int lealtadAlMaestro, Personaje maestro){
        super(nom,bando, fuerza,posicion);
        this.nivelDeManejoNave=nivelDeManejoNave;
        this.lealtadAlMaestro = lealtadAlMaestro;
        this.maestro = maestro;
        this.habilidades= new ArrayList<>();
    }


    public void aprenderHabilidad(Habilidad habilidadAprendida ){ 
        boolean esta= false;
        for(Habilidad h:habilidades){
            if(h == habilidadAprendida){
                esta = true;
                break;
            }
        }
        if(!esta){

            if(habilidadAprendida.getNombre().equals("Manejar Nave")){
                if(this.nivelDeManejoNave>90){
                    this.habilidades.add(habilidadAprendida);
                    System.out.println("Habilidad de manejar nave adquirida!");
                }else{
                    System.out.println("No tienes el nivel suficiente para adquirir esta habilidad. Practica manejr nave!");
                }
            }
            else{
                if(this.getFuerza()>85){
                    habilidades.add(habilidadAprendida);
                    System.out.println("Felicidades! Aprendiste a "+habilidadAprendida.getNombre()+": "+habilidadAprendida.getDescripcion());
                    if(super.getFuerza()<100){
                        if((super.getFuerza() + habilidadAprendida.getAumentoFuerza())>=100){
                            this.setFuerza(100-super.getFuerza());
                            System.out.println("Felicidades, el aprendiz ha alcanzado su maximo potencial de fuerza.");
                        }
                        else{
                            this.setFuerza(habilidadAprendida.getAumentoFuerza());
                            System.out.println("El aprendiz ha aumentado su fuerza a "+habilidadAprendida.getAumentoFuerza());
                        }
                    }
                    else{
                        System.out.println("A pesar de que se haya aprendido esta habilidad, la fuerza del aprendiz no crecera porque hay llegado al maximo.");
                    }        
                }else{
                    System.out.println("No tienes el nivel de fuerza suficiente para adquirir esta habilidad. Entrena tu fuerza!");
                }
            }
            
        }else{
            System.out.println("Ya tienes esa habilidad");
        }
        
    }
    
    public void desobedecerAlMaestro(){ 
            if(lealtadAlMaestro!=0){

                if(this.lealtadAlMaestro-15<=0){
                    System.out.println("Ya no tienes maestro");
                    
                    if(maestro instanceof Jedi){
                        ((Jedi)maestro).borrarAprendiz(this);
                    }
                    else if (maestro instanceof Sith){
                        ((Sith)maestro).borrarAprendiz(this);
                    }

                }else{
                    this.lealtadAlMaestro -= 15;
                    System.out.println("Has desobedecido a "+maestro.getNombre() + ". Tu nivel de lealtad ha bajado a: "+lealtadAlMaestro);
                }
    
            }
        }

    public void setLealtad(int nro){
        this.lealtadAlMaestro=nro;
    }
    public Personaje getMaestro(){
        return maestro;
    }
    public void setMaestro(Personaje maestroNuevo){
        this.maestro=maestroNuevo;
    }
    
    public boolean estaHabilidad(Habilidad h){
        boolean res = false;
        for(Habilidad misH:habilidades){
            if(misH==h){
                res=true;
            }
        }
        return res;
    }
   
    @Override
    public void manejarNave(){
        Random rand = new Random();
        int nroNave = rand.nextInt(NAVES.length);
        String naveSeleccionada = NAVES[nroNave];
        int i =0;
        System.out.println("Aprendiendo a volar una nave! Lo estas haciendo con la nave "+ naveSeleccionada+ " ten cuidado!");
        if(nivelDeManejoNave<100){
            if(this.nivelDeManejoNave+5>=100){
                this.nivelDeManejoNave=100;
                System.out.println("Felicidades haz llegado al maximo nivel de manejo de nave. Puedes reclamar tu habilididad si no la tienes!");
                
            }
            else{
                this.nivelDeManejoNave +=5;
            }
        }
        else{
            System.out.println("El aprendiz ya ha llegado al mayor nivel de manejo de nave posible.");
        }  
    }


    @Override
    public void entrenarFuerza(){
        System.out.println("Entrenando fuerza");
        this.setFuerza(5);
        System.out.println("Tu nuevo nivel de fuerza es: " + super.getFuerza());

    }

    public void entrenarManejoNave(){
        manejarNave();
    }
    @Override 
    public void mostrarInfo(){
        
        if(super.getVidaActual()>0){
            System.out.println("El personaje se encuentra vivo.");
        }
        else if (super.getVidaActual()==0){
            System.out.println("El personaje se encuentra muerto, no podra realizar ninguna accion.");
        }
        System.out.println("El nombre del aprendiz es: "+ super.getNombre());
        System.out.println("La fuerza del aprendiz es: "+ super.getFuerza());
        System.out.println("El bando del aprendiz es: "+ super.getBando());
        System.out.println("La vida actual del aprendiz es: "+ super.getVidaActual());
        System.out.println("La posicion del aprendiz es: "+ super.getPosicion());
        System.out.println("El nivel de manejo de nave del aprendiz es: "+nivelDeManejoNave);
        System.out.println("Su lealtad al maestro eso es: "+lealtadAlMaestro);
        if(maestro!=null){
            System.out.println("Su maestro es: "+ maestro.getNombre());
        }else{
            System.out.println("no tiene maestro momentaneamente");
        }
        
        System.out.println("Sus habilidades son: ");
        for(Habilidad h: habilidades){
            System.out.println(h.getNombre());
        }
    }




    public void mostrarMaestro(){
        if(maestro==null){
            System.out.println("No se puede mostrar al maestro ya que este aprendiz no tiene maestro. Un Jedi o Sith puede reclamar al aprendiz.");
        }
        else{
            System.out.println("El nombre del maestro es: "+maestro.getNombre());
            System.out.println("La fuerza del maestro es: "+maestro.getFuerza());
            System.out.println("El bando del maestro es: "+maestro.getBando());
            System.out.println("La vida actual del maestro es: "+maestro.getVidaActual());
            System.out.println("La posicion del maestro es: "+maestro.getPosicion());
        }
    }


    
}
