import java.time.LocalTime;
import java.util.*;

public class Main {
    private static Jedi miJedi; 
    private static Sith miSith;
    private static Aprendiz miAprendiz;
    private static Droide miDroide;
    private static Ejercito miEjercito;

    private static List<Ejercito> ejercitos = new ArrayList<>();

public static void main(String[] args) {
    
    Scanner scanner = new Scanner(System.in);
    int nroR;

    
    String nombre, bando, posicion; 
    int fuerza;

  
    String rangoJedi,sable;
    int nivelDeSabiduria;


    int nivelDeAgresion;
    boolean inmortalidad;

  
     int nivelDeManejoNave, lealtadAlMaestro;
     Personaje maestro = null; 
     Jedi miMaestroJ = null;  
     Sith miMaestroS = null;
     List<Habilidad> habs;

     
     Habilidad nomHab;
     String descHab;
     int aumentoFuerza;

 
     String nomParte, descParte;

   
     String tipoDeDroide;
     int nivelDeInteligencia;
     List<Parte> partesInt = new ArrayList<>();
     Personaje duenio = null;
     Sith miDueS = null;
     Jedi miDueJ = null;



    
    List<List<String>> datosJedi = LectorCSV.lectorArchivo("_jediData.csv"); 
    List<Jedi> listaJedis = new ArrayList<>(); 

  
     for (List<String> datosLinea : datosJedi) {
        nombre = datosLinea.get(0);
        fuerza = Integer.parseInt(datosLinea.get(1));
        posicion = datosLinea.get(2);
        rangoJedi = datosLinea.get(3);
        sable = datosLinea.get(4);
        nivelDeSabiduria = Integer.parseInt(datosLinea.get(5)); 

      
        Jedi jedi = new Jedi(nombre, fuerza, posicion, rangoJedi, sable, nivelDeSabiduria);
        listaJedis.add(jedi);
    }

    

    List<List<String>> datosSith = LectorCSV.lectorArchivo("_sithData.csv");

    
    List<Sith> listaSiths = new ArrayList<>();

    
    for (List<String> datosLinea : datosSith) {
        nombre = datosLinea.get(0);
        fuerza = Integer.parseInt(datosLinea.get(1));
        posicion = datosLinea.get(2);

        nivelDeAgresion = Integer.parseInt(datosLinea.get(3));
        inmortalidad = Boolean.parseBoolean(datosLinea.get(4));

       
        Sith sith = new Sith(nombre, fuerza, posicion, nivelDeAgresion, inmortalidad);
        listaSiths.add(sith);
    }

    
    List<List<String>> datosPartes = LectorCSV.lectorArchivo("_parteData.csv");

   
    List<Parte> listaPartes = new ArrayList<>();

   
    for (List<String> datosLinea : datosPartes) {
        nomParte = datosLinea.get(0);
        descParte = datosLinea.get(1);

       
        Parte parte = new Parte(nomParte, descParte);
        listaPartes.add(parte);
    }

    
    List<List<String>> datosHabilidades = LectorCSV.lectorArchivo("_habilidadData.csv");

   
    List<Habilidad> listaHabilidades = new ArrayList<>();

  
    for (List<String> datosLinea : datosHabilidades) {
        nombre = datosLinea.get(0);
        descHab = datosLinea.get(1);
        aumentoFuerza = Integer.parseInt(datosLinea.get(2));

        
        Habilidad habilidad = new Habilidad(nombre, descHab, aumentoFuerza);
        listaHabilidades.add(habilidad);
    }

   
    List<List<String>> datosAprendiz = LectorCSV.lectorArchivo("_aprendizData.csv");

   
    List<Aprendiz> listaAprendices = new ArrayList<>();

    
    for (List<String> datosLinea : datosAprendiz) {
        nombre = datosLinea.get(0);
        bando = datosLinea.get(1);
        fuerza = Integer.parseInt(datosLinea.get(2));
        posicion = datosLinea.get(3);

        nivelDeManejoNave = Integer.parseInt(datosLinea.get(4));
        lealtadAlMaestro = Integer.parseInt(datosLinea.get(5));

       
        if(bando.equals("luminoso")){
            Random random = new Random();
            int randomIndex = random.nextInt(listaJedis.size());
            miMaestroJ = listaJedis.get(randomIndex);
            maestro = (Personaje) miMaestroJ;
        }
        else{
            Random random = new Random();
            int randomIndex = random.nextInt(listaSiths.size());
            miMaestroS = listaSiths.get(randomIndex);
            maestro = (Personaje) miMaestroS;
        }

       
        Aprendiz aprendiz = new Aprendiz(nombre, bando, fuerza, posicion, nivelDeManejoNave, lealtadAlMaestro,maestro);
        listaAprendices.add(aprendiz);
        if(bando.equals("luminoso")){
            miMaestroJ.agregarAprendiz(aprendiz);
        }
        else{
            miMaestroS.agregarAprendiz(aprendiz);
        }
        
       
    }

    
    List<List<String>> datosDroide = LectorCSV.lectorArchivo("_droideData.csv");

  
    List<Droide> listaDroides = new ArrayList<>();

  
    for (List<String> datosLinea : datosDroide) {
        nombre = datosLinea.get(0);
        fuerza = Integer.parseInt(datosLinea.get(1));
        tipoDeDroide = datosLinea.get(2);
        nivelDeInteligencia = Integer.parseInt(datosLinea.get(3));

       
        Random random = new Random();
            nroR= random.nextInt(listaJedis.size()+listaSiths.size());
            if(nroR<7){ 
                duenio = listaJedis.get(nroR);
                miDueJ = (Jedi) duenio;

            }
            else{ 
                duenio = listaSiths.get(nroR-7);
                miDueS = (Sith) duenio;  
            }

        
        while (partesInt.size() < 5) {
            int numero = random.nextInt(12); 
            
           
            if (!partesInt.contains(listaPartes.get(numero))) {
                partesInt.add(listaPartes.get(numero));
            }
        }
        
       
        Droide droide = new Droide(nombre, fuerza, tipoDeDroide, nivelDeInteligencia,duenio,partesInt);
        listaDroides.add(droide);
        if(droide.getBando().equals("luminoso")){
            miDueJ.agregarDroide(droide);
        }
        else{
            miDueS.agregarDroide(droide);
        }
    }


   
    System.out.println("\n*STAR WARS: CAMINO A LA GLORIA*\n");
    
    System.out.println("En una galaxia llena de posibilidades, podrás elegir tu propio destino:");
    System.out.println("ser un poderoso Jedi, un temido Sith, un aprendiz en busca de respuestas");
    System.out.println("o incluso un droide con habilidades especiales.");
    System.out.println("No solo forjarás tu camino, sino que también tendrás el poder de crear");
    System.out.println("y liderar tu propio ejército para decidir el futuro de la galaxia.\n");
    
    System.out.println("*¿Estás listo para dejar tu huella? La Fuerza está de tu lado.*");

    boolean flag1 = false;
    while(!flag1){
        boolean flag2 = false;
        System.out.println("Elige tu propia aventura...");
        System.out.println("1. Aventura Jedi");
        System.out.println("2. Aventura Sith");
        System.out.println("3. Aventura Aprendiz");
        System.out.println("4. Aventura Droide");
        System.out.println("5. Crea tu propio ejercito");
        System.out.println("6. Elige un ejercito");
        System.out.println("7. Obtener el personaje mas fuerte");
        System.out.println("8. SALIR");
        System.out.println("\nIngrese un numero válido para continuar: ");


        try {
            int opcion = scanner.nextInt(); 

            switch (opcion) {
                case 1:
                System.out.println("Has elegido la Aventura Jedi.\nAhora elije que Jedi quieres ser:");
                int i = 1;
                for(Jedi j:listaJedis){
                    if(j.getEstado()){
                        System.out.println(i+". "+j.getNombre());
                        i++;
                    }   
                }

                int eleccion = 0;
                boolean eleccionValida = false;

                while (!eleccionValida) {
                    System.out.println("\nIngrese el número correspondiente al Jedi que quiere ser:");

                    try {
                        eleccion = scanner.nextInt();

                        if (eleccion >= 1 && eleccion < i) {
                            eleccionValida = true;
                            miJedi = listaJedis.get(eleccion - 1); 
                            System.out.println("Has elegido ser " + miJedi.getNombre() + ".");
                        } else {
                            System.out.println("Numero fuera de rango. Por favor, elija un número entre 1 y " + listaJedis.size() + ".");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                        scanner.nextLine(); 
                    }
                }
                
                if (miJedi == null) {
                    System.out.println("Error: No se seleccionó un Jedi.");
                    break;
                }
                    
                while (!flag2) {
                    System.out.println("Que quieres hacer con tu personaje? ");
                    System.out.println("1. Meditar");
                    System.out.println("2. Prever futuro");
                    System.out.println("3. Adoptar un Aprendiz");
                    System.out.println("4. Curar a otro personaje");
                    System.out.println("5. Atacar a otro personaje");
                    System.out.println("6. Destruir Inmortalidad de un Sith");
                    System.out.println("7. Manejar una Nave (puedes ir a otro planeta!)");
                    System.out.println("8. Mostrar sus datos");
                    System.out.println("9. ATRAS");
                    System.out.println("\nElija una opción para continuar: ");

                    try {
                        int subOpcion = scanner.nextInt();
                         Random random = new Random();
                        switch (subOpcion) {
                            case 1: 
                                miJedi.meditar(); 
                                break;
                            case 2: 

                                miJedi.preveerFuturo();
                                break;
                            case 3:
                                miJedi.agregarAprendiz(listaAprendices);
                                break;
                            case 4: 
                                eleccion = 0;
                                eleccionValida = false;
                                Personaje curado=null;
                                List<Personaje>heridos=new ArrayList<>();

                                System.out.println("Eliga al personaje que quiera curar:");            
                                i = 1;
                                for(Jedi j:listaJedis){
                                    if(j.getVidaActual()!= 100 && j.getNombre()!= miJedi.getNombre()){
                                        System.out.println(i+". "+j.getNombre());
                                        i++;
                                        heridos.add((Personaje)j);
                                    }
                                }
                                for(Aprendiz a: listaAprendices){
                                    if(a.getVidaActual()!= 100){
                                        System.out.println(i+". "+a.getNombre());
                                        i++;
                                        heridos.add((Personaje)a);
                                    }
                                }
                                for(Sith s: listaSiths){
                                    if(s.getVidaActual()!= 100){
                                        System.out.println(i+". "+s.getNombre());
                                        i++;
                                        heridos.add((Personaje)s);
                                    }
                                }
                                for(Droide d: listaDroides){
                                    if(d.getVidaActual()!= 100){
                                        System.out.println(i+". "+d.getNombre());
                                        i++;
                                        heridos.add((Personaje)d);
                                    }
                                }

                                if(heridos.size()==0){
                                    System.out.println("No hay personajes heridos para curar");
                                    break;
                                }
                                while (!eleccionValida) {
                                    System.out.println("\nIngrese el número correspondiente al personaje que quiera curar:");
                                    try {
                                        eleccion = scanner.nextInt();
                                        
                                        if (eleccion >= 1 && eleccion < i) {
                                            eleccionValida = true;
                                            curado = heridos.get(eleccion - 1); 
                                            System.out.println("Has elegido curar " + curado.getNombre() + ".");
                                        } else {
                                            System.out.println("Numero fuera de rango. Por favor, elija un número entre 1 y " + listaJedis.size() + ".");
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                        scanner.nextLine(); 
                                    }
                                }
                                if (curado != null) {
                                    miJedi.curar(curado); 
                                }
                            break;
                            

                            case 5: 
                                System.out.println("A quien quieres atacar?");
                                System.out.println("1. a un Sith");
                                System.out.println("2. a un aprendiz Sith");
                                System.out.println("3. a un Droide");


                                int opcionAtaque = 0;
                                boolean opcionValida = false;

                                while (!opcionValida) {
                                    System.out.println("Ingrese el número correspondiente a su elección:");

                                    try {
                                        opcionAtaque = scanner.nextInt();

                                        if (opcionAtaque >= 1 && opcionAtaque <= 3) {
                                            opcionValida = true;
                                            random = new Random();
                                    
                                            switch (opcionAtaque) {
                                                case 1:
                                                    nroR = random.nextInt(listaSiths.size());
                                                    miJedi.atacar(listaSiths.get(nroR));
                                                    break;
                                                case 2:
                                                    System.out.println("Atacando a un aprendiz Sith...");
                                                    List<Aprendiz> apSith = new ArrayList<>();
                                                    for(Aprendiz a:listaAprendices){
                                                        if(a.getBando().equals("oscuro")){
                                                            apSith.add(a);
                                                        }
                                                    }
                                                    nroR = random.nextInt(apSith.size());
                                                    miJedi.atacar(apSith.get(nroR));
                                             
                                                    break;

                                                case 3:
                                                    System.out.println("Atacando a un Droide...");
                                                    nroR = random.nextInt(listaDroides.size());
                                                    miJedi.atacar(listaDroides.get(nroR));
                                                    break;
                                            }
                                        } else {
                                            System.out.println("Opción fuera de rango. Por favor, elija una opción entre 1 y 3.");
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                        scanner.nextLine(); 
                                        }
                                    }
                                
                                break;

                        
                            case 6: 
                                random = new Random();
                                nroR = random.nextInt(listaSiths.size());
                                miSith = listaSiths.get(nroR);
                                miSith.destruirInmortalidad(miJedi);
                                
                               
                                
                                break;
                            case 7: 
                                System.out.println("Manejando nave...");
                               
                                miJedi.manejarNave();
                                break;
                            case 8: 
                                System.out.println("Mostrando tus datos...");
                                miJedi.mostrarInfo();
                                break;
                            case 9: 
                                System.out.println("Regresando al menú principal...");
                                flag2 = true; 
                                break;
                            default:
                                System.out.println("Opción no válida. Por favor, ingrese un número entre 1 y 9.");
                                break;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                        scanner.nextLine(); 
                    }
                }
                break;
            
                
                    case 2:
                    System.out.println("Has elegido la Aventura Sith.\nAhora elije que Sith quieres ser:");
                    i = 1;
                    for(Sith s:listaSiths){
                        if(s.getEstado()){
                            System.out.println(i+". "+s.getNombre());
                            i++;
                        }
                        
                    }

                    eleccion = 0;
                    eleccionValida = false;

                    while (!eleccionValida) {
                        System.out.println("\nIngrese el número correspondiente al Sith que quiere ser:");

                        try {
                            eleccion = scanner.nextInt();

                            if (eleccion >= 1 && eleccion < i) {
                                eleccionValida = true;
                                miSith = listaSiths.get(eleccion - 1); 
                                System.out.println("Has elegido ser " + miSith.getNombre() + ".");
                            } else {
                                System.out.println("Numero fuera de rango. Por favor, elija un número entre 1 y " + i + ".");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Entrada no válida. Por favor, ingrese un número.");
                            scanner.nextLine(); 
                        }
                    }
                   
                    if (miSith == null) {
                        System.out.println("Error: No se seleccionó un Sith.");
                        break;
                    }
                    while (!flag2) {
                        System.out.println("Que quieres hacer con tu personaje? ");
                        System.out.println("1. Matar a otro personaje");
                        System.out.println("2. Realizar Ritual de inmortalidad");
                        System.out.println("3. Adoptar un Aprendiz");
                        System.out.println("4. Atacar a otro personaje");
                        System.out.println("5. Manejar una Nave (puedes ir a otro planeta!)");
                        System.out.println("6. Mostrar sus datos");
                        System.out.println("7. ATRAS");
                        System.out.println("\nElija una opción para continuar: ");
                    
                        try {
                            int subOpcion = scanner.nextInt();
                            
                            switch (subOpcion) {

                                case 1:
                                        
                                    System.out.println("A quien quieres matar?");
                                    System.out.println("1. a un Jedi");
                                    System.out.println("2. a un aprendiz Jedi");


                                    int opcionAtaque = 0;
                                    boolean opcionValida = false;
                                    Personaje victima=null;
                                    while (!opcionValida) {
                                        
                                        System.out.println("Ingrese el número correspondiente a su elección:");

                                        try {
                                            opcionAtaque = scanner.nextInt();

                                            if (opcionAtaque >= 1 && opcionAtaque <= 2) {
                                                opcionValida = true;
                                            }
                                        }
                                        catch (InputMismatchException e) {
                                            System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                            scanner.nextLine(); 
                                            }
                                    }
                                    if(opcionAtaque==1){
                                        eleccion = 0;
                                        eleccionValida = false;
                                        System.out.println("Eliga al Jedi:");            
                                        i = 1;
                                        List<Jedi> jediDisp= new ArrayList<>();
                                        for(Jedi j:listaJedis){
                                            if(j.getEstado()){
                                                System.out.println(i+". "+j.getNombre());
                                                jediDisp.add(j);
                                                i++;
                                            }
                                        }
                                        while (!eleccionValida) {
                                            System.out.println("\nIngrese el número correspondiente al Jedi que quiere matar:");
                                            try {
                                                eleccion = scanner.nextInt();
                                                
                                                if (eleccion >= 1 && eleccion < i) {
                                                    eleccionValida = true;
                                                    victima = jediDisp.get(eleccion - 1); 
                                                    System.out.println("Has elegido matar " + victima.getNombre() + ".");
                                                } else {
                                                    System.out.println("Numero fuera de rango. Por favor, elija un número entre 1 y " + listaJedis.size() + ".");
                                                }
                                            } catch (InputMismatchException e) {
                                                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                                scanner.nextLine(); 
                                            }
                                        }
                                    }

                                    else if (opcionAtaque==2){
                                        eleccion=0;
                                        eleccionValida=false;
                                        System.out.println("\nIngrese el número correspondiente al Aprendiz que quiere matar:");
                                            
                                        i = 1;
                                        List<Aprendiz> aprendizDisp= new ArrayList<>();
                                        for(Aprendiz a:listaAprendices){
                                            if(a.getEstado()){
                                                System.out.println(i+". "+a.getNombre());
                                                aprendizDisp.add(a);
                                                i++;
                                            }
                                        }
                                        
                                        while (!eleccionValida) {
                                            try {
                                                eleccion = scanner.nextInt();
                                                
                                                if (eleccion >= 1 && eleccion < i) {
                                                    eleccionValida = true;
                                                    victima = aprendizDisp.get(eleccion - 1); 
                                                    System.out.println("Has elegido matar " + victima.getNombre() + ".");
                                                } else {
                                                    System.out.println("Numero fuera de rango. Por favor, elija un número entre 1 y " + listaJedis.size() + ".");
                                                }
                                            } 
                                            catch (InputMismatchException e) {
                                                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                                scanner.nextLine(); 
                                            }
                                    }
                                }
                                        miSith.matar(victima);
                                break;
                        
                                case 2:
                                    miSith.ritualDeInmortalidad();
                                break;

                                case 3:
                                    miSith.agregarAprendiz(listaAprendices);
                                break;

                                case 4:
                                    System.out.println("A quien quieres atacar?");
                                    System.out.println("1. a un Jedi");
                                    System.out.println("2. a un aprendiz Jedi");
                                    System.out.println("3. a un Droide");


                                    opcionAtaque = 0;
                                    opcionValida = false;

                                    while (!opcionValida) {
                                        System.out.println("Ingrese el número correspondiente a su elección:");

                                        try {
                                            opcionAtaque = scanner.nextInt();

                                            if (opcionAtaque >= 1 && opcionAtaque <= 3) {
                                                opcionValida = true;
                                                Random random = new Random();
                                        
                                                switch (opcionAtaque) {
                                                    case 1:
                                                        System.out.println("Atacando a un Jedi...");
                                                        nroR = random.nextInt(listaJedis.size());
                                                        miSith.atacar(listaJedis.get(nroR));
                                                        break;
                                                    case 2:
                                                        System.out.println("Atacando a un aprendiz Jedi...");
                                                        List<Aprendiz> apJedi = new ArrayList<>();
                                                        for(Aprendiz a:listaAprendices){
                                                            if(a.getBando().equals("luminoso")){
                                                                apJedi.add(a);
                                                            }
                                                        }
                                                        nroR = random.nextInt(apJedi.size());
                                                        miSith.atacar(apJedi.get(nroR));
                                                
                                                        break;

                                                    case 3:
                                                        System.out.println("Atacando a un Droide...");
                                                        nroR = random.nextInt(listaDroides.size());
                                                        miSith.atacar(listaDroides.get(nroR));
                                                        break;
                                                }
                                            } else {
                                                System.out.println("Opción fuera de rango. Por favor, elija una opción entre 1 y 3.");
                                            }
                                        } catch (InputMismatchException e) {
                                            System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                            scanner.nextLine(); 
                                            }
                                        }

                                break;

                                case 5:
                                    miSith.manejarNave();
                                break;

                                case 6:
                                    System.out.println("Mostrando tus datos...");
                                    miSith.mostrarInfo();
                                break;

                                case 7:
                                    System.out.println("Regresando al menú principal...");
                                    flag2 = true; 

                                break;

                                default:
                                System.out.println("Opción no válida. Por favor, ingrese un número entre 1 y 9.");
                                break;

                            }
                        }
                        catch (InputMismatchException e) {
                            System.out.println("Entrada no valida. Por favor, ingrese un numero.");
                            scanner.nextLine(); 
                        }
                    }
               
                    break;
                    
                case 3:
                System.out.println("Has elegido la Aventura Aprendiz.\nAhora elije que Aprendiz quieres ser:");
                i = 1;
                for(Aprendiz a:listaAprendices){
                    if(a.getEstado()){
                        System.out.println(i+". "+a.getNombre());
                        i++;
                    }
                    
                }

                eleccion = 0;
                eleccionValida = false;

                while (!eleccionValida) {
                    System.out.println("\nIngrese el numero correspondiente al Aprendiz que quiere ser: ");

                    try {
                        eleccion = scanner.nextInt();

                        if (eleccion >= 1 && eleccion < i) {
                            eleccionValida = true;
                            miAprendiz = listaAprendices.get(eleccion - 1); 
                            System.out.println("Has elegido ser " + miAprendiz.getNombre() + ".");
                        } else {
                            System.out.println("Numero fuera de rango. Por favor, elija un número entre 1 y " + i + ".");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                        scanner.nextLine(); 
                    }
                }
              
                if (miAprendiz == null) {
                    System.out.println("Error: No se seleccionó un Aprendiz.");
                    break;
                }
                while (!flag2) {
                    System.out.println("Que quieres hacer con tu personaje? ");
                    System.out.println("1. Aprender Habilidad");
                    System.out.println("2. Desobedecer al Maestro");
                    System.out.println("3. Entrenar Fuerza");
                    System.out.println("4. Ejercitar Manejo Nave");
                    System.out.println("5. Mostrar sus datos");
                    System.out.println("6. ATRAS");
                    System.out.println("\nElija una opción para continuar: ");
                
                    try {
                        int subOpcion = scanner.nextInt();

                        switch (subOpcion) {

                            case 1:
                                i =1;
                                List<Habilidad> habsDisp = new ArrayList<>();
                                for(Habilidad h: listaHabilidades){
                                    if(!miAprendiz.estaHabilidad(h)){
                                        System.out.println(i+". "+h.getNombre() + ": " + h.getDescripcion());
                                        habsDisp.add(h);
                                        i++;
                                    }
                                }

                                if(!habsDisp.isEmpty()){
                                    eleccion = 0;
                                    eleccionValida = false;
            
                                    while (!eleccionValida) {
                                        System.out.println("\nIngrese el número correspondiente a la habilidad que quiera aprender:");
            
                                        try {
                                            eleccion = scanner.nextInt();
            
                                            if (eleccion >= 1 && eleccion < i) {
                                                eleccionValida = true;
                                                nomHab = habsDisp.get(eleccion - 1); 
                                                miAprendiz.aprenderHabilidad(nomHab);
                                            } else {
                                                System.out.println("Numero fuera de rango. Por favor, elija un número entre 1 y " + i + ".");
                                            }
                                        } catch (InputMismatchException e) {
                                            System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                            scanner.nextLine(); 
                                        }
                                    }
                                }else{
                                    System.out.println("Ya has aprendido todas las habilidades!");
                                }
                            
                            break;


                            case 2:
                                miAprendiz.desobedecerAlMaestro();
                            break;


                            case 3:
                                miAprendiz.entrenarFuerza();
                            break;


                            case 4:
                                miAprendiz.entrenarManejoNave();
                            break;

                            case 5:
                                System.out.println("Mostrando tus datos...");
                                miAprendiz.mostrarInfo();
                            break;



                            case 6:
                                    System.out.println("Regresando al menú principal...");
                                    flag2 = true; 
                            break;


                            default:
                                System.out.println("Opción no válida. Por favor, ingrese un número entre 1 y 9.");
                            break;

                        }
                    }catch (InputMismatchException e) {
                        System.out.println("Entrada no valida. Por favor, ingrese un numero.");
                        scanner.nextLine(); 
                    }
                }


                    break;


                case 4:
                flag2=false;
                System.out.println("Has elegido la Aventura Droide.");
                System.out.println("Ahora elije que Droide quieres ser:");
                int m = 1;
                for(Droide d:listaDroides){
                    System.out.println(m+". "+d.getNombre());
                    m++;
                }

                eleccion = 0;
                eleccionValida = false;

                while (!eleccionValida) {
                    System.out.println("\nIngrese el número correspondiente al Droide que quiere ser:");

                    try {
                        eleccion = scanner.nextInt();

                        if (eleccion >= 1 && eleccion <= listaDroides.size()) {
                            eleccionValida = true;
                            miDroide = listaDroides.get(eleccion - 1); // -1 para convertir a índice de lista
                            System.out.println("Has elegido ser " + miDroide.getNombre() + ".");
                        } else {
                            System.out.println("Numero fuera de rango. Por favor, elija un número entre 1 y " + listaJedis.size() + ".");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                        scanner.nextLine(); 
                    }
                }
                
                if (miDroide == null) {
                    System.out.println("Error: No se seleccionó un Droide.");
                    break;
                }
                while (!flag2) {
                    System.out.println("\n");
                    System.out.println("Que quieres hacer con tu personaje? ");
                    System.out.println("1. Mostrar datos del dueño del Droide");
                    System.out.println("2. Aumentar su nivel de inteligencia");
                    System.out.println("3. Mostrar todas sus partes");
                    System.out.println("4. Reparar una de sus piezas rotas");
                    System.out.println("5. Atacar a otro personaje");
                    System.out.println("6. Ser reclamado por un amo");
                    System.out.println("7. Mostrar sus datos");
                    System.out.println("8. ATRAS");
                    System.out.println("\nElija una opción para continuar: ");

                    try {
                        int subOpcion = scanner.nextInt(); 
                        switch (subOpcion) {
                            case 1: 
                                miDroide.mostrarDatosDuenio(); 
                                break;
                            case 2: 
                                int aumento = 0;  
                                boolean inputValido = false;  

                                while (!inputValido) { 
                                    try {
                                        System.out.print("Ingrese un valor entero para aumento (del 1 al 100): ");
                                        aumento = scanner.nextInt();  
                                        if (aumento >= 1 && aumento <= 100) {
                                            inputValido = true;  
                                            System.out.println("Error: El valor debe estar entre 1 y 100. Inténtalo de nuevo.");
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("Error: Debes ingresar un número entero.");
                                        scanner.nextLine();  
                                    }
                                }
                                miDroide.aumentarInteligencia(aumento);
                                break;
                            case 3:
                                miDroide.mostrarPartes();
                                break;
                            case 4: 
                            Random random=new Random();
                            int partesRotasSize = miDroide.getPartesRotas().size();
                            if (partesRotasSize == 0) {
                                System.out.println("Felicidades, tu Droide no tiene ninguna parte rota para reparar.");
                            } else {
                                System.out.println("Se eligirá una pieza rota al azar para reparar:");
                                LocalTime horaActual = LocalTime.now();
                                
                                
                                if (partesRotasSize > 0) {
                                    int parte = random.nextInt(partesRotasSize);  
                                    System.out.println("La parte rota que será reparada es: " + miDroide.getPartesRotas().get(parte).getNombrePieza());
                                    miDroide.repararPieza(miDroide.getPartesRotas().get(parte), horaActual);
                                    System.out.println("Felicidades, se ha reparado exitosamente" ); 
                                }
                            }
                            break;
                            
        
                            case 5: 
                                System.out.println("A quien quieres atacar?");
                                System.out.println("1. a un Sith");
                                System.out.println("2. a un Jedi");
                                System.out.println("3. a un aprendiz");
                                System.out.println("4. a un Droide");
                                
                                int opcionAtaque = 0;
                                boolean opcionValida = false;
                                random = new Random();

                                while (!opcionValida) {
                                    System.out.println("Ingrese el número correspondiente a su elección:");

                                    try {
                                        opcionAtaque = scanner.nextInt();

                                        if (opcionAtaque >= 1 && opcionAtaque <= 4) {
                                            opcionValida = true;
                                            
                                    
                                            switch (opcionAtaque) {
                                                case 1:
                                                    nroR = random.nextInt(listaSiths.size()-1);
                                                    miDroide.atacar(listaSiths.get(nroR));
                                                    break;
                                                case 2:
                                                    nroR = random.nextInt(listaJedis.size()-1);
                                                    miDroide.atacar(listaJedis.get(nroR));
                                                    break;
                                                case 3:
                                                    System.out.println("Atacando a un aprendiz");
                                                    List<Aprendiz> ap = new ArrayList<>();
                                                    for(Aprendiz a:listaAprendices){
                                                        if(!a.getBando().equals(miDroide.getBando())){
                                                            ap.add(a);
                                                        }
                                                    }
                                                    nroR = random.nextInt(ap.size()-1);
                                                    miDroide.atacar(ap.get(nroR));
                                            
                                                    break;

                                                case 4:
                                                    System.out.println("Atacando a un Droide");
                                                    List<Droide> dr = new ArrayList<>();
                                                    for(Droide a: listaDroides){
                                                        if(!a.getBando().equals(miDroide.getBando())){
                                                            dr.add(a);
                                                        }
                                                    }
                                                    nroR = random.nextInt(dr.size()-1);
                                                    miDroide.atacar(dr.get(nroR));
                                            
                                                    break;
                                            }
                                        } else {
                                            System.out.println("Opción fuera de rango. Por favor, elija una opción entre 1 y 3.");
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                        scanner.nextLine(); 
                                        }
                                    }
                                
                                    break;

                            case 6: 
                                    miDroide.serReclamado(listaJedis, listaSiths);
                                break;
                            case 7: 
                                System.out.println("Mostrando tus datos...");
                                miDroide.mostrarInfo();
                                break;
                            case 8: 
                                System.out.println("Regresando al menú principal...");
                                flag2 = true; 
                                break;
                            default:
                                System.out.println("Opción no válida. Por favor, ingrese un número entre 1 y 9.");
                                break;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                        scanner.nextLine(); 
                    }
                }
                break;

                case 5:
                    System.out.println("Crea tu propio ejército.");
                    System.out.println("Ingrese el nombre del nuevo ejército:");
                    scanner.nextLine();
                    String nombreEjercito = scanner.nextLine();
            
                    
                    boolean nombreExistente = false;
                    for (Ejercito ejercito : ejercitos) {
                        if (ejercito.getNombre().equalsIgnoreCase(nombreEjercito)) {
                            nombreExistente = true;
                            break;
                        }
                    }
            
                    if (nombreExistente) {
                        System.out.println("Este nombre ya está en uso. Por favor, elija otro nombre.");
                    } else {
                        boolean opcionValida = false;
                        while (!opcionValida) {
                            System.out.println("Seleccione el bando para su ejército:");
                            System.out.println("1. Bando oscuro");
                            System.out.println("2. Bando luminoso");
                            System.out.print("Ingrese su opción: ");
            
                            try {
                                opcion = scanner.nextInt();
                                
                                if (opcion == 1) {
                                    Ejercito ejercito = new Ejercito("oscuro", nombreEjercito);
                                    ejercitos.add(ejercito); 
                                    System.out.println("Ejército del bando oscuro creado exitosamente.");
                                    opcionValida = true;
                                } else if (opcion == 2) {
                                    Ejercito ejercito = new Ejercito("luminoso", nombreEjercito); 
                                    ejercitos.add(ejercito); 
                                    System.out.println("Ejército del bando luminoso creado exitosamente.");
                                    opcionValida = true;
                                } else {
                                    System.out.println("Opción fuera de rango. Por favor, ingrese 1 o 2.");
                                }
                            } catch (Exception e) {
                                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                scanner.nextLine(); 
                            }
                        }
                    }
                    break;

                    case 6: 
                        if (ejercitos.isEmpty()) {
                            System.out.println("No ha creado ningún ejército. Puede hacerlo desde la opción 5 del menú.");
                        } else {
                            System.out.println("Elige un ejército de la lista:");
                        
                         
                            for (i = 0; i < ejercitos.size(); i++) {
                                System.out.println((i + 1) + ". " + ejercitos.get(i).getNombre() + " - Bando: " + ejercitos.get(i).getBando());
                            }
                        
                            int seleccion = 0;
                            boolean seleccionValida = false;
                        
                            while (!seleccionValida) {
                                System.out.print("Ingrese el número del ejército que desea seleccionar: ");
                        
                                try {
                                    seleccion = scanner.nextInt();
                        
                                    if (seleccion >= 1 && seleccion <= ejercitos.size()) {
                                        miEjercito = ejercitos.get(seleccion - 1); 
                                        System.out.println("Ha seleccionado el ejército " + miEjercito.getNombre() + " del bando " + miEjercito.getBando());
                                        seleccionValida = true; 
                                    } else {
                                        System.out.println("Número fuera de rango. Por favor, ingrese un número entre 1 y " + ejercitos.size());
                                    }
                                } catch (Exception e) {
                                    System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                    scanner.nextLine(); 
                                }
                            }
                    
                            System.out.println("¿Desea (1) Reclutar o (2) Expulsar un miembro o (3) mostrar soldados?");
                            int accion = 0;
                            boolean accionValida = false;
                    
                            while (!accionValida) {
                                System.out.print("Ingrese 1 para Reclutar o 2 para Expulsar o 3 para Mostrar: ");
                                try {
                                    accion = scanner.nextInt();
                                    if (accion == 1 || accion == 2 || accion ==3) {
                                        accionValida = true;
                                    } else {
                                        System.out.println("Opción no válida. Por favor, ingrese 1 o 2.");
                                    }
                                } catch (Exception e) {
                                    System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                    scanner.nextLine(); 
                                }
                            }
                    
                            if (accion == 1) {
                                
                                System.out.println("Seleccione un personaje para reclutar en el ejército " + miEjercito.getNombre() + ":");
                    
                                List<Personaje> todosPersonajes = new ArrayList<>();
                                int index = 1;
                    
                                for (Aprendiz aprendiz : listaAprendices) {
                                    System.out.println(index + ". " + aprendiz.getNombre() + " - Bando: " + aprendiz.getBando());
                                    todosPersonajes.add(aprendiz);
                                    index++;
                                }
                                for (Droide droide : listaDroides) {
                                    System.out.println(index + ". " + droide.getNombre() + " - Bando: " + droide.getBando());
                                    todosPersonajes.add(droide);
                                    index++;
                                }
                                for (Jedi jedi : listaJedis) {
                                    System.out.println(index + ". " + jedi.getNombre() + " - Bando: " + jedi.getBando());
                                    todosPersonajes.add(jedi);
                                    index++;
                                }
                                for (Sith sith : listaSiths) {
                                    System.out.println(index + ". " + sith.getNombre() + " - Bando: " + sith.getBando());
                                    todosPersonajes.add(sith);
                                    index++;
                                }
                    
                                int seleccionPersonaje = 0;
                                boolean seleccionPersonajeValida = false;
                    
                                while (!seleccionPersonajeValida) {
                                    System.out.print("Ingrese el número del personaje que desea reclutar: ");
                                    try {
                                        seleccionPersonaje = scanner.nextInt();
                                        if (seleccionPersonaje >= 1 && seleccionPersonaje <= todosPersonajes.size()) {
                                            seleccionPersonajeValida = true;
                                        } else {
                                            System.out.println("Número fuera de rango. Por favor, elija un número válido.");
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                        scanner.nextLine(); 
                                    }
                                }
                    
                                Personaje personajeSeleccionado = todosPersonajes.get(seleccionPersonaje - 1);
                    
                              
                                miEjercito.reclutarMiembro(personajeSeleccionado);
                    
                            } else if (accion == 2) {
                               
                                if (miEjercito.getMiembros().isEmpty()) {
                                    System.out.println("El ejército " + miEjercito.getNombre() + " no tiene miembros para expulsar.");
                                } else {
                                    System.out.println("Seleccione un miembro para expulsar del ejército " + miEjercito.getNombre() + ":");
                    
                                    List<Personaje> miembrosEjercito = miEjercito.getMiembros();
                                    for ( i = 0; i < miembrosEjercito.size(); i++) {
                                        System.out.println((i + 1) + ". " + miembrosEjercito.get(i).getNombre() + " - Bando: " + miembrosEjercito.get(i).getBando());
                                    }
                    
                                    int seleccionMiembro = 0;
                                    boolean seleccionMiembroValida = false;
                    
                                    while (!seleccionMiembroValida) {
                                        System.out.print("Ingrese el número del miembro que desea expulsar: ");
                                        try {
                                            seleccionMiembro = scanner.nextInt();
                                            if (seleccionMiembro >= 1 && seleccionMiembro <= miembrosEjercito.size()) {
                                                seleccionMiembroValida = true;
                                            } else {
                                                System.out.println("Número fuera de rango. Por favor, elija un número válido.");
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Entrada no válida. Por favor, ingrese un número.");
                                            scanner.nextLine(); 
                                        }
                                    }
                    
                                    Personaje personajeExpulsado = miembrosEjercito.get(seleccionMiembro - 1);
                    
                                  
                                    miEjercito.expulsarMiembro(personajeExpulsado);
                                    System.out.println("El personaje " + personajeExpulsado.getNombre() + " ha sido expulsado del ejército " + miEjercito.getNombre() + ".");
                                }
                            } else if(accion ==3){
                                for(Personaje r: miEjercito.getMiembros()){
                                    r.mostrarInfo();
                                    System.out.println("\n");
                                }
                            }
                        }
                    break;
                
                case 7:
    
               
                int fuerzaMaxima = Integer.MIN_VALUE;

                for (Aprendiz aprendiz : listaAprendices) {
                    fuerzaMaxima = Math.max(fuerzaMaxima, aprendiz.getFuerza());
                }
                for (Sith sith : listaSiths) {
                    fuerzaMaxima = Math.max(fuerzaMaxima, sith.getFuerza());
                }
                for (Jedi jedi : listaJedis) {
                    fuerzaMaxima = Math.max(fuerzaMaxima, jedi.getFuerza());
                }
                for (Droide droide : listaDroides) {
                    fuerzaMaxima = Math.max(fuerzaMaxima, droide.getFuerza());
                }

              
                List<Personaje> personajesMasFuertes = new ArrayList<>();

                for (Aprendiz aprendiz : listaAprendices) {
                    if (aprendiz.getFuerza() == fuerzaMaxima) {
                        personajesMasFuertes.add(aprendiz);
                    }
                }
                for (Sith sith : listaSiths) {
                    if (sith.getFuerza() == fuerzaMaxima) {
                        personajesMasFuertes.add(sith);
                    }
                }
                for (Jedi jedi : listaJedis) {
                    if (jedi.getFuerza() == fuerzaMaxima) {
                        personajesMasFuertes.add(jedi);
                    }
                }
                for (Droide droide : listaDroides) {
                    if (droide.getFuerza() == fuerzaMaxima) {
                        personajesMasFuertes.add(droide);
                    }
                }

        
                System.out.println("Personajes más fuertes con fuerza " + fuerzaMaxima + ":");
                for (Personaje personaje : personajesMasFuertes) {
                    System.out.println(personaje.getNombre());
                }
                break;

                case 8:
                    System.out.println("Saliendo del juego... Que la fuerza te acompañe!");
                    flag1 = true; 
                    break;

            
                default:
                    System.out.println("Opción no válida. Por favor, ingrese un numero entre 1 y 8.");
                    break;
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada no válida. Por favor, ingrese un número.");
            scanner.nextLine(); 
        }
        }
        scanner.close();
    }
}

