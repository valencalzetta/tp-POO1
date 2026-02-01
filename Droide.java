import java.time.LocalTime;
import java.util.*;

public class Droide extends Personaje {
    private String tipoDeDroide;
    private int nivelDeInteligencia;
    private Personaje duenio;
    private List<Parte> partesIntactas;
    private List <Parte> partesRotas;
    private List <Reparacion> reparaciones;


    public Droide(String nom, int fuerza, String tipoDeDroide, int nivelDeInteligencia, Personaje duenio, List<Parte> partesInt){
        super(nom, duenio.getBando(), fuerza, duenio.getPosicion());
        this.tipoDeDroide=tipoDeDroide;
        this.duenio=duenio;
        this.nivelDeInteligencia=nivelDeInteligencia;
        this.partesIntactas=partesInt;
        this.partesRotas=new ArrayList<>();
        this.reparaciones= new ArrayList<>();
    }

    public List<Parte> getPartesIntactas(){
        return partesIntactas;
    }
    public List<Parte>getPartesRotas(){
        return partesRotas;
    }
    public void setDuenio(){
        this.duenio=null;
    }
    

    public void serReclamado(List <Jedi>jedis, List <Sith>siths ){
        Scanner scanner=new Scanner(System.in);
        int resp = 0;

        if(duenio==null){
            System.out.println("Quien quieres que reclame al droide:");
            while( resp!=1 && resp!=2){
                try {
                    System.out.println("1: Jedi   2: Sith");
                    resp = scanner.nextInt();

                    
                } catch (Exception e) {
                    System.out.println("Ingrese dato valido");
                }
            }
            int i = 1;
            List<Personaje> persDisp = new ArrayList<>();
            switch (resp) {
                case 1:
                    for(Jedi j:jedis){
                        if(j.getEstado()){
                            persDisp.add(j);
                            System.out.println(i+". " + j.getNombre());
                            i++;
                        }  
                    }
                    break;

                case 2:
                    for(Sith s:siths){
                        if(s.getEstado()){
                            persDisp.add(s);
                            System.out.println(i+". "+ s.getNombre());
                            i++;
                        }  
                    break;
                }
            }

            if(persDisp.isEmpty()){
                System.out.println("No hay personaje que puede adoptarte.");
            }
            else{
                resp = 0;
                while(resp ==0 || resp>persDisp.size()){
                    try {
                        System.out.println("Ingrese numero del personaje que quiera elegir: ");
                        resp = scanner.nextInt();
            
                    } catch (Exception e) {
                        System.out.println("Ingrese dato valido");
                    }
                    }
                    Personaje miDuenio = persDisp.get(resp-1);
                    this.duenio= miDuenio;
                    if(miDuenio.getBando().equals("luminoso")){
                        ((Jedi)miDuenio).agregarDroide(this);
                    }
                    else if (miDuenio.getBando().equals("oscuro")){
                        ((Sith)miDuenio).agregarDroide(this);
                    }
                }
                System.out.println("El droide fue reclamado con exito!");
        }
        else{
            System.out.println("El droide no puede ser reclamado por otro amo ya que posee un amo actualmente.");
        }
    }
    
    public void mostrarDatosDuenio(){
    
        if(this.duenio==null){
            System.out.println("Los datos del duenio no se pueden mostrar ya que los datos del droide han sido eliminados o su duenio está muerto, asignese desde el menú un nuevo duenio ");
        }
        else{
            System.out.println("El nombre del duenio de este droide es: "+duenio.getNombre());
            System.out.println("El bando del duenio es: "+duenio.getBando());
            System.out.println("La fuerza del duenio es: "+duenio.getFuerza());
            System.out.println("La posicion del duenio es de: "+duenio.getPosicion());
            }
    }

    public void aumentarInteligencia(int aumento){
        if(nivelDeInteligencia+aumento>=100){
            this.nivelDeInteligencia=100;
            System.out.println("Felicidades, el nivel de inteligencia del droide "+super.getNombre()+" ha llegado a su capacidad maxima.");
        }
        else{
            this.nivelDeInteligencia=nivelDeInteligencia+aumento;
            System.out.println("Operacion realizada, el nuevo nivel de inteligencia del droide "+super.getNombre()+" es: "+nivelDeInteligencia);
        }
    }

    public void repararPieza(Parte parteRota, LocalTime fecha){
        boolean verif = false;
        for(Parte p: partesRotas){
            if(p==parteRota){
                verif = true;
                break;
            }
        }
        if(verif){
            partesRotas.remove(parteRota);
            partesIntactas.add(parteRota);
            if(super.getEstado()==false){
                super.setEstado(true);
            }
            Reparacion reparacion= new Reparacion(fecha, parteRota);
            reparaciones.add(reparacion);
            for(Reparacion r: reparaciones){
                System.out.println("Se reparó "+(r.getParteArreglada()).getNombrePieza()+" en la hora "+r.getFecha());
            }
           
        }
        else{
            System.out.println("El droide no tiene esa parte rota");
        }             
    }
    
    public void romperPieza(Parte parteRota, Personaje agresor){
        partesRotas.add(parteRota);
        partesIntactas.remove(parteRota);
        System.out.println("Droide: " + this.getNombre() + " esta descompuesto, su pieza: "+parteRota.getNombrePieza()+" ha sido rota por: "+agresor.getNombre());
        if (partesIntactas.size()==0){
            super.setEstado(false);
        }
        
    }

    public void mostrarPartes(){
        System.out.println("Se mostraran a continuacion las partes intactas: ");
        if(partesIntactas.isEmpty()){
            System.out.println("¡Oh! No tienes partes intactas, todas tus partes estan rotas");
        }
        else{
            for(Parte p: partesIntactas){
                System.out.println(p.getNombrePieza()+ ": "+p.getDescripcion());
            }
        }

        System.out.println("Se mostraran a continuacion las partes rotas: ");
        if(partesRotas.size()==0){
            System.out.println("¡Felicidades! Todas sus partes se encuentran intactas");
        }
        else{
            for(Parte p: partesRotas){
                System.out.println(p.getNombrePieza()+ ": "+p.getDescripcion());
            }
            System.out.println("Deberias reparlas lo antes posible.");
        }

    }
    @Override
    public void mostrarInfo(){
        if(super.getVidaActual()>0){
            System.out.println("El personaje se encuentra vivo.");
        }
        else if (super.getVidaActual()==0){
            System.out.println("El personaje se encuentra muerto, no podra realizar ninguna accion.");
        }
        if(super.getNombre()==null){
            System.out.println("Los datos del droide han sido borrados. Si quieres puedes hacer que un Sith o Jedi reclame al droide para llenar los datos.");
        }
        else{
            System.out.println("El nombre del droide es: "+super.getNombre());
            System.out.println("El bando del droide es: "+super.getBando());
            System.out.println("La fuerza del droide es: "+super.getFuerza());
            System.out.println("La vida actual del droide es: "+super.getVidaActual());
            System.out.println("La posicion del droide es: "+super.getPosicion());
            if(super.getEstado()){
                System.out.println("El droide se encuentra utilizable");
            }
            else{
                System.out.println("El droide no se encuentra en estado utilizable");
            }

            if(duenio==null){
                System.out.println("El droide no posee dueño.");
            }
            else{
                System.out.println("El duenio del droide es: "+duenio.getNombre());
            }
           
            System.out.println("El nivel de inteligencia del droide es: "+this.nivelDeInteligencia);
            if(partesRotas.size()==0){
                System.out.println("El droide no tiene partes rotas.");
            }
            else{
                System.out.println("Las partes rotas del droide son: ");
                for(Parte parteRota: partesRotas){
                    System.out.println(parteRota.getNombrePieza());
                    System.out.println(parteRota.getDescripcion());
                }
            }
            if(partesIntactas.size()==0){
                System.out.println("El droide tiene todas sus partes rotas.");
            }
            else{
                System.out.println("Las partes intactas del droide son: ");
                for(Parte parteIntacta: partesIntactas){
                    System.out.println(parteIntacta.getNombrePieza());
                    System.out.println(parteIntacta.getDescripcion());
                }
            }
            if(reparaciones.size()==0){
                System.out.println("El droide aun no ha tenido reparaciones.");
            }
            else{
                System.out.println("Las reparaciones del droide fueron:");
                for(Reparacion reparacion: reparaciones){
                    System.out.println("La fecha de la reaparacion es: "+reparacion.getFecha());
                    System.out.println("La pieza arreglada es: "+reparacion.getParteArreglada());
                }
            }
        }
    }
}

