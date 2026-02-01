import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Sith extends Personaje implements IManejoNave {
    private int nivelDeAgresion;
    private boolean inmortalidad;
    private List<Droide>droides;
    private List<Aprendiz>aprendices;


    public Sith(String nom, int fuerza,String posicion, int nivelDeAgresion, boolean inmortalidad){
        super(nom,"oscuro", fuerza, posicion);
        this.nivelDeAgresion = nivelDeAgresion;
        this.inmortalidad=false;
        this.droides= new ArrayList<>();
        this.aprendices= new ArrayList<>();

    }
   
    public void agregarDroide(Droide nuevoDroide){
        droides.add(nuevoDroide);
    }
    public void borrarDroide(Droide droideEliminado){
        droideEliminado.setDuenio();
        droides.remove(droideEliminado);
    }
    
    public List<Droide> getDroides(){
        return droides;
    }
    public List<Aprendiz> getAprendices(){
        return aprendices;
    }
    public void borrarAprendiz (Aprendiz aprendizEliminado){
        aprendizEliminado.setMaestro(null);
        aprendices.remove(aprendizEliminado);
    }
    public void borrarTodosAprendices(){
        for(Aprendiz a: aprendices){
            a.setMaestro(null);
        }
        aprendices.clear();
    }
    public void borrarTodosDroides(){
        for(Droide d: droides){
            d.setDuenio();
        }
        droides.clear();
    }

    public void agregarAprendiz(List<Aprendiz> aprendices) {
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Elige al aprendiz que quieres adoptar");

        List<Aprendiz> apDisp = new ArrayList<>();
        int i = 1;

       
        for (Aprendiz a : aprendices) {
            if (a.getMaestro() == null && a.getBando().equals("oscuro")) {
                System.out.println(i + ". " + a.getNombre());
                apDisp.add(a);
                i++;
            }
        }

        
        if (!apDisp.isEmpty()) {
            int resp = 0;
            while (resp == 0 || resp > apDisp.size()) {
                try {
                    System.out.println("Elija un número de la lista: ");
                    resp = scanner.nextInt();

                   
                    if (resp <= 0 || resp > apDisp.size()) {
                        System.out.println("Número fuera de rango. Por favor, elija un número válido.");
                        resp = 0; 
                    }
                } catch (Exception e) {
                    System.err.println("Ingrese dato válido");
                    scanner.nextLine();
                    resp = 0; 
                }
            }
          
            Aprendiz aprendizSeleccionado = apDisp.get(resp - 1);
            agregarAprendiz(aprendizSeleccionado);
            aprendizSeleccionado.setMaestro(this); 
            aprendizSeleccionado.setLealtad(100);
            System.out.println("Has adoptado a " + aprendizSeleccionado.getNombre() + " como tu aprendiz.");
        } else {
            System.out.println("Por el momento no hay aprendices sin maestros. Si un aprendiz desobedece lo suficiente a un maestro, se quedará sin uno y podrás reclamarlo.");
        }
    }

    
    public void agregarAprendiz(Aprendiz newAp){ 
        this.aprendices.add(newAp);
    }
    
    public void matar(Personaje persAMatar){
        if(persAMatar instanceof Droide ||persAMatar instanceof Sith ){
            System.out.println("Error, solo puedes matar a un Jedi o un aprendiz");
        }
        else{

            if(this.getFuerza()>= persAMatar.getFuerza()){
                persAMatar.setVidaActual(-(persAMatar.getVidaActual()));
                persAMatar.setEstado(false);
                if(persAMatar instanceof Jedi){
                    ((Jedi)persAMatar).borrarTodosAprendices();
                    ((Jedi)persAMatar).borrarTodosDroides();
                }
                System.out.println("Por realizar ese ataque " +persAMatar.getNombre()+ " ha muerto, solo un Jedi lo podra resucitar.");
                if(nivelDeAgresion+5>=0){
                    System.out.println("Felicidades, tu nivel de agresion llego al 100%.");
                    this.nivelDeAgresion=100;
                }
                else{
                    this.nivelDeAgresion+=5;
                    System.out.println("Felicidades, tu nivel de agresion ha subido a "+this.nivelDeAgresion);

                } 
                
                if (inmortalidad==false){
                    if(super.getVidaActual()-5<=0){
                        this.setVidaActual(-1);
    
                    }
                    else{
                        this.setVidaActual(-5);
                    }  
                }
            } else{
                System.out.println("No tienes la fuerza suficiente para matar a " + persAMatar.getNombre());
            }
            
        }
    }

    public void ritualDeInmortalidad(){
        if(nivelDeAgresion<=85){
            System.out.println("El nivel de agresion del Sith no es lo suficientemente grande para hacer el ritual de inmortalidad. Debe herir o matar a otros personajes para que sea suficiente.");
        }
        else if (nivelDeAgresion>85){
            super.setVidaActual(100);;
            this.inmortalidad=true;
            System.out.println("Felicidades "+ super.getNombre() + ", ahora eres inmortal!");
        }
    }

    
    public void destruirInmortalidad(Jedi jed) {
        if (this.inmortalidad == true) { 
            if (jed.getNivelDeSabiduria() >= 90) {
                this.setInmortalidad(false);
                jed.setVidaActual(jed.getVidaActual() - 20); 
                System.out.println(this.getNombre() + " ya no es inmortal.");
            } else {
                System.out.println("El nivel de sabiduría del Jedi no es lo suficientemente poderoso para quitarle la inmortalidad al Sith. Medita más para subir tu nivel de sabiduría y derrotarlo.");
            }
        } else {
            System.out.println(this.getNombre() + " no era inmortal.");
        }
    }
    

    public boolean getInmortalidad(){
        return inmortalidad;
    }
    public void setInmortalidad(boolean nuevaInmortalidad){
        this.inmortalidad=nuevaInmortalidad;
    }

   
    @Override
    public void mostrarInfo(){
        if(super.getVidaActual()>0){
            System.out.println("El personaje se encuentra vivo.");
        }
        else if (super.getVidaActual()==0){
            System.out.println("El personaje se encuentra muerto, no podra realizar ninguna accion.");
        }
        System.out.println("El nombre del Sith es: "+ super.getNombre());
        System.out.println("La fuerza del Sith es: "+ super.getFuerza());
        System.out.println("La vida actual del Sith es: "+ super.getVidaActual());
        System.out.println("La posicion del Sith es: "+ super.getPosicion());
        System.out.println("Su nivel de agresion es: "+ this.nivelDeAgresion);
        if(inmortalidad==true){
            System.out.println("Es un Sith inmortal.");
        }

        if(aprendices.size()==0){
            System.out.println("El Jedi no posee aprendices.");
        }
        else{
            System.out.println("Sus aprendices son: ");
            for(Aprendiz a: aprendices){
                System.out.println(a.getNombre());
            }
        }
        if(droides.size()==0){
            System.out.println("El Jedi no posee droides.");
        }
        else{
            System.out.println("Sus droides son: ");
            for(Droide d: droides){
                System.out.println(d.getNombre());
            }
        }
    }

    @Override
    public void manejarNave(){
        Random rand = new Random();
        int nroNave = rand.nextInt(NAVES.length);
        String naveSeleccionada = NAVES[nroNave];
        Scanner stdin = new Scanner(System.in);
        String destino = "\0";
        while(destino.equals("\0")){
            try {
                System.out.println("A donde desea viajar?");
                destino = stdin.nextLine();
                
            } catch (Exception e) {
                System.out.println("Ha ingresado un dato invalido, la nave no se pudo pilotear");
            }
        }
        super.setPosicion(destino);
        System.out.println("Piloteando nave "+ naveSeleccionada + " hacia "+destino);
        
    }
}