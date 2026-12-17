/*
 Fecha: 15/10/2026
 Autor: AMLosa
 Descripción: Readme.md
*/



import java.util.Random;
import java.util.Scanner;
import utils.Colores;
import utils.LectorConsola;

public class JuegoFutbol {

    public static Scanner teclado = new Scanner(System.in);

    // CONSTANTES DEL JUEGO
    
    
    public static final String[] POSICIONES = {"izquierda", "derecha", "centro"};

    // Dinero recaudado
    public static final int PREMIO_GOL = 100;
    public static final int BONUS_PERFECTO = 500;
    public static final int PENALIZACION_FALLO = 50;

    // Tienda
    public static final int COSTE_POCION_ENERGIA = 100;
    public static final int COSTE_POCION_TIRO = 100;

    // Energía y tanda
    public static final int ENERGIA_MAX = 100;
    public static final int COSTE_ENERGIA = 10;
    public static final int RECUPERACION_DESCANSO = 10;
    public static final int TIROS = 5;

    
    // DATOS DE LA PARTIDA (los comparten todos los métodos)
    // MALA PRÁCTICA PORQUE ESTAN COMO VARIABLES GLOBALES

    public static int partidasJugadas;

    // Dinero
    public static int dineroTotal;
    public static int dineroRonda;

    // Energía y pociones
    public static int energia;
    public static int pocionTiro;
    public static int pocionEnergia;

    // Estadísticas de la ronda
    public static int goles;
    public static int paradas;
    public static int tiroIzquierda;
    public static int tiroDerecha;
    public static int tiroCentro;
    public static int totalTirosRonda;

    // Estadísticas de todas las partidas
    public static int totalTirosGlobal;
    public static int totalGolesGlobal;
    public static int totalTirosIzquierda;
    public static int totalTirosCentro;
    public static int totalTirosDerecha;
    public static int totalParadas;



    public static void main(String[] args) {

        int opcionMenu;

        prepararPartida();

        mostrarTitulo();

        // Empieza el juego y muestra un menu.


        // MENU PRINCIPAL
        do {
            mostrarMenu();
            opcionMenu = LectorConsola.pedirEntero(teclado, "Introduce una opción del menú (1-5): " , 1, 5);
            ejecutarOpcion(opcionMenu);
            
        } while (opcionMenu!=5);

        teclado.close();

    }


    public static void mostrarTitulo(){

        System.out.println(Colores.AZUL + "-------------------------------------");
        System.out.println("|           PENALTY FOOTBALL        |");
        System.out.println("-------------------------------------"+ Colores.RESET);
    }

    public static void mostrarMenu(){
            
            System.out.println(Colores.AZUL + "------------------------------------------------");
            System.out.println("|               1. INICIAR JUEGO               |");
            System.out.println("|                 2. DESCANSAR                 |");
            System.out.println("|               3. VER ESTADISTICAS            |");
            System.out.println("|               4. ENTRAR TIENDA               |");
            System.out.println("|                   5. SALIR                   |");
            System.out.println("------------------------------------------------" + Colores.RESET);
    }

    // OPCION 1
    public static void iniciarJuego() {
    // INICIAMOS JUEGO
    if (energia < 10) {
        System.out.println("Has querido entrar a jugar pero tu jugador tiene menos de 10 de energía. \nPuedes ponerte a descansar desde el menú.");
    } else {
        jugarTanda();
    }
    }

    // TANDA COMPLETA DE TIROS
    public static void jugarTanda() {
    partidasJugadas++;
            System.out.println(Colores.VERDE + "Has empezado a jugar, tienes 5 tiros, puedes elegir entre tirar a la izquierda, centro o derecha."+ Colores.RESET);

            //Variable para que el portero pueda elegir una opcion automaticamente.

            Random aleatorio = new Random();

            reiniciarEstadisticasRonda();
                                    
        
            // QUITAMOS EL COSTE DE ENERGIA PARA QUE VAYA CANSANDOSE EL JUGADOR
            energia-=COSTE_ENERGIA;

            // EJECUCION DE LA TANDA
            for (int contador = 0; contador < TIROS; contador++){
                String direccionNormalizada = pedirDireccion();
                registrarDireccion(direccionNormalizada);
                lanzarPenalti(direccionNormalizada, aleatorio);
            }

            calcularDineroRonda();
            mostrarEstadisticasRonda();
    }

    // Inicializamos todas las variables de estadisticas de la ronda.
    public static void reiniciarEstadisticasRonda() {
        goles = 0;
        paradas = 0;
        tiroIzquierda = 0;
        tiroDerecha = 0;
        tiroCentro = 0;
        totalTirosRonda = 0;
    }

    public static String pedirDireccion() {
        boolean posicionValida;
        String direccionNormalizada;

        do {
                
                String direccionJugador = LectorConsola.pedirTexto(teclado, "Elige la posicion donde quieres tirar el penalti: ");
                direccionNormalizada = direccionJugador.toLowerCase().trim();

                
                posicionValida = esPosicionValida(direccionNormalizada);

                if (!posicionValida){
                    System.out.println(Colores.ROJO + "\nPosicion incorrecta, vuelve a intentarlo\n" + Colores.RESET);
                }
                return direccionNormalizada;
            } while (!posicionValida);
    }
    


    public static boolean esPosicionValida(String direccion) {
        boolean posicionValida = false;
        int i = 0;
        while (i < POSICIONES.length && !posicionValida) {
            if (direccion.equals(POSICIONES[i])){
                posicionValida = true;
            }
            i++;
        }
        return posicionValida;
    }

    // Suma el tiro a las estadísticas de la ronda y a las globales según el lado elegido
    public static void registrarDireccion(String direccionNormalizada){
        if ("izquierda".equals(direccionNormalizada)) {
            tiroIzquierda++;
            totalTirosIzquierda++;


        } else if ("derecha".equals(direccionNormalizada)) {
            tiroDerecha++;
            totalTirosDerecha++;

        } else {
            tiroCentro++;
            totalTirosCentro++;
        }
    }

    public static void lanzarPenalti(String direccionNormalizada, Random aleatorio){
        String direccionPortero = POSICIONES[aleatorio.nextInt(POSICIONES.length)];
        System.out.println("El portero se tira a " + direccionPortero);
        totalTirosRonda++;
        totalTirosGlobal++;

        if (direccionNormalizada.equals(direccionPortero)){
            System.out.println(Colores.ROJO + "FALLOO ¡El portero ha conseguido parar el penalti!" + Colores.RESET);
            paradas++;
            totalParadas++;

        } else {
            System.out.println(Colores.VERDE + "¡GOOOOOOOOL!" + Colores.RESET);
            goles++;
            totalGolesGlobal++;
        }
    }

    

    public static void calcularDineroRonda(){
        int ganancias = goles * PREMIO_GOL;
        int perdidas = paradas * PENALIZACION_FALLO;
        dineroRonda = ganancias - perdidas;


        if (goles == TIROS) {
            dineroRonda += BONUS_PERFECTO;
            System.out.println(Colores.AMARILLO + "¡¡PARTIDO PERFECTO!! Has metido los " + TIROS + " penaltis, bonus de " + BONUS_PERFECTO + " euros " + Colores.RESET);
        }

        dineroTotal += dineroRonda;
        if (dineroTotal < 0){
            dineroTotal = 0;
        }
    }

    // ESTADÍSTICAS DE LA RONDA
    public static void mostrarEstadisticasRonda(){
        System.out.println(Colores.AZUL + "---------------------------------------------");
        System.out.println("|               ESTADÍSTICAS                |");
        System.out.println("---------------------------------------------" + Colores.RESET);
        
        // Activamos el color amarillo para todo el bloque de datos
        System.out.print(Colores.AMARILLO);
        
        // %-30s alinea el texto a la izquierda reservando 30 caracteres
        // %10d o %9d alinea el número a la derecha reservando 10 o 9 caracteres
        System.out.printf("| %-30s %10d |%n", "Tiros realizados:", totalTirosRonda);
        System.out.printf("| %-30s %10d |%n", "Goles marcados:", goles);
        System.out.printf("| %-30s %10d |%n", "Paradas del portero:", paradas);
        System.out.printf("| %-28s %9dEUR |%n", "Dinero ganado en esta ronda:", dineroRonda);
        System.out.printf("| %-28s %9dEUR |%n", "Dinero total acumulado:", dineroTotal);
        System.out.printf("| %-30s %10d |%n", "Total energía:", energia);
        System.out.printf("| %-30s %10d |%n", "Total pociones tiro:", pocionTiro);
        System.out.printf("| %-30s %10d |%n", "Total pociones energía:", pocionEnergia);
        System.out.printf("| %-30s %10d |%n", "Tiros por el lado izquierdo:", tiroIzquierda);
        System.out.printf("| %-30s %10d |%n", "Tiros por el lado derecho:", tiroDerecha);
        System.out.printf("| %-30s %10d |%n", "Tiros por el centro:", tiroCentro);
        
        // Restablecemos el color al final de los datos
        System.out.print(Colores.RESET);
    }
    // OPCION 2
        // DESCANSAMOS

        public static void descansar(){
            if (partidasJugadas > 0){
                if (energia >= ENERGIA_MAX){
                    System.out.println(Colores.ROJO + "Tienes el maximo de energía. No necesitas descansar más.\n" + Colores.RESET);
                } else {
                    energia = energia + RECUPERACION_DESCANSO;
                    System.out.println(Colores.VERDE + "Has decidido descansar esta ronda para ganar energía. Has conseguido 10 puntos más de energía. Ahora tienes: " + energia + Colores.RESET);
                }
        } else {
            System.out.println(Colores.ROJO + "Todavía no has jugado ninguna vez, para descansar tienes que jugar al menos 1 vez" + Colores.RESET);
        }
    }
                    
                    

    // OPCION 3
    // ESTADISTICAS GLOBALES

    public static void mostrarEstadisticasGlobales() {
        if (partidasJugadas > 0){
            System.out.println("Has decidido ver las estadisticas de la partida.");
        
            System.out.println(Colores.AZUL + "-------------------------------------------------");
            System.out.println("|             ESTADÍSTICAS GLOBALES             |");
            System.out.println("-------------------------------------------------" + Colores.RESET);
        
            // Activamos el color amarillo para todo el bloque de datos
            System.out.print(Colores.AMARILLO); 
        
            // %-35s alinea el texto a la izquierda reservando 35 caracteres
            // %8d o %9d alinea el número a la derecha reservando 8 o 9 caracteres
            System.out.printf("| %-33s %8dEUR |%n", "Dinero ganado en la ultima ronda:", dineroRonda);
            System.out.printf("| %-33s %8dEUR |%n", "Dinero total acumulado:", dineroTotal);
            System.out.printf("| %-35s %9d |%n", "Total energía:", energia);
            System.out.printf("| %-35s %9d |%n", "Total pociones de tiro:", pocionTiro);
            System.out.printf("| %-35s %9d |%n", "Total pociones de energía:", pocionEnergia);
            System.out.printf("| %-35s %9d |%n", "Tiros totales realizados:", totalTirosGlobal);
            System.out.printf("| %-35s %9d |%n", "Goles totales marcados:", totalGolesGlobal);
            System.out.printf("| %-35s %9d |%n", "Paradas totales del portero:", totalParadas);
            System.out.printf("| %-35s %9d |%n", "Tiros por el lado izquierdo:", totalTirosIzquierda);
            System.out.printf("| %-35s %9d |%n", "Tiros por el lado derecho:", totalTirosDerecha);
            System.out.printf("| %-35s %9d |%n", "Tiros por el centro:", totalTirosCentro);
        
            // Restablecemos el color al final de los datos
            System.out.print(Colores.RESET); 
    } else {
        System.out.println("Todavia no has realizado ninguna tanda de penaltis. No tienes estadísticas que mostrar.\n");
    }
    
    } 
    
    
    // OPCION 4
    // TIENDA 
    public static void entrarTienda(){
        if (partidasJugadas > 0){
        System.out.println(Colores.AZUL + "Has entrado a la tienda, puedes comprar (Poción Tiro, Poción Energia)." + Colores.RESET);
            do{
                comprarProducto();
            } while (LectorConsola.pedirSiNo(teclado, "¿Quieres seguir comprando en la tienda? (s,n)"));
            System.out.println("Has salido de la tienda. ¡Hasta pronto!");
        } else {
        System.out.println(Colores.ROJO + "Todavia no has jugado ninguna vez, para entrar a la tienda tienes que jugar al menos 1 vez." + Colores.RESET);
    
        }
    }

    // Pide el producto hasta que sea válido e intenta comprarlo
    public static void comprarProducto(){
            boolean compraValida = false;
            do {
                String compraTienda = LectorConsola.pedirTexto(teclado, "Elige el producto que quieres comprar (tiro, energia(sin tilde)): ").trim().toLowerCase();
                if ("tiro".equals(compraTienda)){
                    if (pagar(COSTE_POCION_TIRO)){
                        pocionTiro++;
                        System.out.println(Colores.VERDE + "Has comprado una poción de tiro." + Colores.RESET);
                        
                    }
                    compraValida = true;

                } else if ("energia".equals(compraTienda)){
                    if (pagar(COSTE_POCION_ENERGIA)){
                        pocionEnergia++;
                        System.out.println(Colores.VERDE + "Has comprado una poción de energía." + Colores.RESET);
                    }
                    compraValida = true;

                } else {
                    System.out.println(Colores.ROJO + "No has elegido una opcion valida, intentalo de nuevo. (tiro, energia)" + Colores.RESET);
                }
                
        } while (!compraValida);
    }

    // Descuenta el coste si hay dinero suficiente; si no, avisa. Devuelve true si se ha podido pagar.
    public static boolean pagar (int coste){
        if (dineroTotal >= COSTE_POCION_TIRO){
            dineroTotal-=COSTE_POCION_TIRO;
            return true;
        }
        System.out.println(Colores.ROJO + "No tienes suficiente dinero para comprar esta poción" + Colores.RESET);
        return false;
    }
    


    // OPCION 5
    public static void salir() {
        if (partidasJugadas > 0){
            System.out.println(Colores.ROJO + "Has decidido dejar de jugar, gracias por jugar. Te llevas " + dineroTotal + " euros. ¡Hasta pronto!" + Colores.RESET);

        } else {  
            System.out.println(Colores.ROJO + "Has decidido salir del juego, hasta pronto" + Colores.RESET);

        }
    }
            
    // Inicializamos las variables para dar las estadisticas de todas las partidas
    public static void prepararPartida() {
        totalTirosGlobal = 0;
        totalParadas = 0;
        totalGolesGlobal = 0;
        totalTirosIzquierda = 0;
        totalTirosCentro = 0;
        totalTirosDerecha = 0;

        energia = 100;
        pocionEnergia = 0;
        pocionTiro = 0;

        partidasJugadas = 0; // Para que nos de un mensaje de despedida u otro
        dineroTotal = 0;
        dineroRonda = 0;
    }

    public static void ejecutarOpcion(int opcionMenu){
        switch (opcionMenu) {
                case 1:
                    // INICIAMOS JUEGO
                    iniciarJuego();
                    break;
            
                case 2:
                    // DESCANSAMOS
                    descansar();
                    break;

                case 3:
                    // ESTADISTICAS GLOBALES 
                    mostrarEstadisticasGlobales();
                    break;
                
                case 4:
                    entrarTienda();
                break;

                case 5:
                    // FIN DEL JUEGO
                    salir();
                    break;

                default:
                    System.out.println(Colores.ROJO + "Has introducido una opción no válida, elige una opcion entre 1-5." + Colores.RESET);
                    break;
                }
    } 

}
