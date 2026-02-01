
import java.util.*;
public class Jedi extends Personaje implements IManejoNave{
    private String rangoJedi, sable;
    private int nivelDeSabiduria;
    private List<Droide>droides;
    private List<Aprendiz>aprendices;

    public Jedi(String nom,int fuerza, String posicion, String rangoJedi, String sable, int nivelDeSabiduria){
        super(nom,"luminoso", fuerza, posicion);
        this.rangoJedi = rangoJedi;
        this.sable = sable;
        this.nivelDeSabiduria=nivelDeSabiduria;
        this.droides=new ArrayList<>();
        this.aprendices=new ArrayList<>();
    }


    public void agregarDroide(Droide nuevoDroide){
        droides.add(nuevoDroide);
    }
 
    public List<Droide> getDroides(){
        return droides;
    }
    public void borrarTodosDroides(){
        for(Droide d: droides){
            d.setDuenio();
        }
        droides.clear();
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
    
    public void agregarAprendiz(List<Aprendiz> aprendices) {
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Elige al aprendiz que quieres adoptar");

        List<Aprendiz> apDisp = new ArrayList<>();
        int i = 1;

       
        for (Aprendiz a : aprendices) {
            if (a.getMaestro() == null && a.getBando().equals("luminoso")) {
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

    public void meditar(){
        System.out.println("Estamos meditando,conectándonos con la fuerza\nPor cuanto tiempo quieres meditar? (De su respuesta en minutos)");
        Scanner stdin = new Scanner(System.in); 
        int minsMed=0;
        boolean flag = false;
        while (!flag) {
            try {
                minsMed = stdin.nextInt();
                if (minsMed >= 0) {
                    flag = true; 
                } else {
                    System.out.println("Ingrese un número válido");
                }
            } catch (Exception e) {
                System.out.println("Ingrese un número válido");
                stdin.nextLine(); 
            }
        }
        
        if(minsMed<=5){
            if(nivelDeSabiduria+5>100){
                this.nivelDeSabiduria=100;
            }
            else{
                this.nivelDeSabiduria+=5;
            }
        }

        else if(minsMed>5 && minsMed<=10){
            if(nivelDeSabiduria+5>100){
                this.nivelDeSabiduria=100;
            }
            else{
                this.nivelDeSabiduria+=5;
            }
        }
        else if(minsMed>10 && minsMed<=20){
            if(nivelDeSabiduria+8>100){
                this.nivelDeSabiduria=100;
            }
            else{
                this.nivelDeSabiduria+=8;
            }}
        else{
            if(nivelDeSabiduria+10>100){
                this.nivelDeSabiduria=100;
            }
            else{
                this.nivelDeSabiduria+=10;
            }}
        System.out.println("Su nuevo nivel de sabiduria es: "+ this.nivelDeSabiduria);
    } 

    public void preveerFuturo(){
        Scanner scanner=new Scanner(System.in);
        if(nivelDeSabiduria>=90){
            System.out.println("El jedi puede preveer el futuro.");
            Random random=new Random();
            int aleatorio= random.nextInt(6) + 1;
            switch (aleatorio){
                case 1:
                    System.out.println("El jedi" + this.getNombre()+" ha tenido una vision en la que la Orden Jedi está siendo atacada o fragmentada por los Sith. Ve imágenes de soldados marchando, luces rojas en el horizonte y siente un aura oscura, simbolizando el ascenso de una figura poderosa y maligna.");
                    break;
                case 2:
                    System.out.println("El jedi" + this.getNombre()+" ha tenido una vision en la que ve a alguien especial que se convertirá en el Elegido para balancear la Fuerza. La visión es vaga y ambigua, muestra solo destellos de esta persona con habilidades excepcionales y señales de un futuro incierto, donde podría unirse al Lado Oscuro o luchar por el bien.");
                    break;
                case 3:
                    System.out.println("El jedi" + this.getNombre()+" ha tenido una vision en la que ve un planeta inexplorado donde se esconde un antiguo templo Jedi o Sith, lleno de conocimiento prohibido o armas poderosas. El Jedi puede ver mapas estelares cambiantes, siente la presencia de espíritus ancestrales y recibe un impulso para explorar o evitar ese lugar ¿Quieres que el Jedi vaya a este planeta? (Si/No):");
                    String respuesta=scanner.nextLine();
                    while(!respuesta.equalsIgnoreCase("Si")&& !respuesta.equalsIgnoreCase("No")){
                        System.out.println("La respuesta ingresada no es opcion, por favor ingrese Si o No:");
                        respuesta=scanner.nextLine();
                    }
                    if(respuesta.equalsIgnoreCase("Si")){
                        this.setPosicion("Planeta desconocido encontrado por la vision");
                        System.out.println("La posicion del Jedi actualmente es en el planeta desconocido encontrado por la vision.");
                    }
                    break;
                case 4:
                    System.out.println("El jedi" + this.getNombre()+" ha tenido una vision en la que ve a sus compañeros en peligro, luchando en una batalla que aún no ha ocurrido. Escenarios de caos, como campos de batalla y duelos con sables de luz, muestran el precio de una decisión futura o una advertencia sobre una traición en su propio círculo, el Jedi debe actuar de inmediato.");
                    break;
                
                case 5:
                    System.out.println("El jedi" + this.getNombre()+" ha tenido visiones del equilibrio de la Fuerza siendo manipulado, tal vez por el surgimiento de nuevas facciones o una figura poderosa que altere las dinámicas de poder. Ve como la naturaleza misma se altera (como tormentas o distorsiones en el espacio) debido a cambios en la Fuerza.");
                    break;
                case 6:
                    System.out.println("El jedi" + this.getNombre()+" ha tenido una vision de esperanza, donde ve la galaxia en armonía. Esta visión muestra a los Jedi en paz con el resto de la galaxia, como símbolo de una era de prosperidad. Es una visión idealista que impulsa a "+this.getNombre()+" a tomar decisiones difíciles para proteger ese futuro.");
                    break;
            } 
    }
    else{
        System.out.println("El nivel de sabiduria del Jedi "+this.getNombre()+" no es el suficiente para que pueda preveer el futuro. Para alcanzar el nivel de sabiduria requerido el Jedi debe meditar.");
    }
   
}

    public void curar(Personaje personajeCurado){ 
        Scanner scanner=new Scanner(System.in);

        
        if(personajeCurado.getBando().equals("oscuro")){
            System.out.println("El personaje que el Jedi quiere curar es del lado oscuro, ¿seguro que quieres curarlo?:");
            String respuesta=scanner.nextLine(); 

            while(!respuesta.equalsIgnoreCase("Si")&& !respuesta.equalsIgnoreCase("No")){
                System.out.println("La respuesta ingresada no es una opcion, por favor ingresa Si o No");
                respuesta=scanner.nextLine(); 
            }
            if(respuesta.equalsIgnoreCase("Si")){
                realizarCuracion(personajeCurado);
            }
            else{
                System.out.println(personajeCurado.getNombre()+" no sera curado por ser del Lado Oscuro.");
            }
        }
       
        else{
            realizarCuracion(personajeCurado);
        }
       
    } 

    public void realizarCuracion(Personaje personajeCurado){ 
        Scanner scanner=new Scanner(System.in);

        
        if(personajeCurado.getVidaActual()==0){
            System.out.println(personajeCurado.getNombre()+" está muerto, ¿deseas revivirlo?, si lo revives perderas un 5% de tu vida actual (contesta con si/no)");
            String respuesta=scanner.nextLine();

            while(!respuesta.equalsIgnoreCase("Si")&&!respuesta.equalsIgnoreCase("No")){
                System.out.println("La respuesta ingresada no es una opcion, por favor ingresa Si o No");
                respuesta=scanner.nextLine(); 
            }
            
            if(respuesta.equalsIgnoreCase("Si")){
                revivir(personajeCurado);
            }
            else{
                System.out.println(personajeCurado.getNombre()+" permanecera muerto hasta que un Jedi lo reviva.");
            }
        }
        else if (personajeCurado.getVidaActual()==100){
            System.out.println("El personaje ya tiene el 100 de vida, no se lo puede curar.");
        }
        
        else if (personajeCurado.getVidaActual()>0){
            personajeCurado.setVidaActual(10);
            System.out.println("Has curado a: " + personajeCurado.getNombre()+ " Que bondadoso eres! Su nuevo porcentaje de vida actual es: "+personajeCurado.getVidaActual());
        }
        
    }
   
    public void revivir(Personaje personajeCurado){ 
        if(personajeCurado.getEstado()==true){
            System.out.println("No se puede revivir al personaje ya que este se encuentra vivo, su vida actual es de: "+personajeCurado.getVidaActual());
        }
        else{
            personajeCurado.setEstado(true);
            personajeCurado.setVidaActual(10);
            this.setVidaActual(-(this.getVidaActual()*0.05));
            System.out.println("Has revivido a: " + personajeCurado.getNombre()+ " Que bondadoso eres!");
        }   
    }

    public int getNivelDeSabiduria(){
        return this.nivelDeSabiduria;
    }
    
    @Override
    public void mostrarInfo(){
        if(super.getVidaActual()>0){
            System.out.println("El personaje se encuentra vivo.");
        }
        else if (super.getVidaActual()==0){
            System.out.println("El personaje se encuentra muerto, no podra realizar ninguna accion.");
        }
        System.out.println("El nombre del Jedi es: "+super.getNombre());
        System.out.println("La fuerza del Jedi es: "+super.getFuerza());
        System.out.println("La vida actual del Jedi es: "+super.getVidaActual());
        System.out.println("La posicion del Jedi es: "+super.getPosicion());
        System.out.println("El rango del Jedi es: "+rangoJedi);
        System.out.println("Su sable es el: "+sable);
        System.out.println("Su nivel de sabiduria es: "+nivelDeSabiduria);
        if(nivelDeSabiduria>=90){
            System.out.println("Puede preveer el futuro");
        }
        else{
            System.out.println("No puede preveer el futuro");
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

        String destino = "";
        while (destino.trim().isEmpty()) { 
            System.out.println("¿A dónde desea viajar?");
            destino = stdin.nextLine();
            
            if (destino.trim().isEmpty()) {
                System.out.println("Destino inválido. Por favor, ingrese un destino válido.");
            }
        }
        super.setPosicion(destino);
        System.out.println("Piloteando nave "+ naveSeleccionada + " hacia "+destino);
        
    }

}