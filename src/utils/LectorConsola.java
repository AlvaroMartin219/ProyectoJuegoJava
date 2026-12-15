package utils;
import java.time.LocalDate;
import java.util.Scanner;

public class LectorConsola {
        public static double pedirDecimal (Scanner teclado, String mensaje, double min, double max){
        boolean valido = false;
        double valor = 0;

        // Mientras el dato introducido por el usuario no sea valido seguimos pidiendo el dato

        do { 
            valido = false;
            System.out.print(mensaje);

            // Con metodo hasNextInt() comprobamos que sea un valor entero. Más adelante usaremos excepciones

            if (teclado.hasNextDouble()){
                valor = teclado.nextDouble();
                teclado.nextLine(); //Limpiamos el salto de linea que deja nextInt

                if (valor >= min && valor <= max){
                    valido = true;
                } else {
                    System.out.println("El nº debe estar comprendido entre: " + min + " y " + max);
                }
            } else { // Escribió un valor que no era nº entero
                teclado.nextLine(); // Descata lo que el usuario escribiera
                System.out.println("Escriba un numero decimal valido comprendido entre " + min + " y " + max);
            }
            
        } while (!valido);
        return valor;
    }

    public static String pedirTexto (Scanner teclado, String mensaje){
        System.out.print(mensaje);
        String cadena = teclado.nextLine();
        return cadena;
    }



    public static boolean pedirSiNo(Scanner teclado, String mensaje) {
        String respuesta;

        do {
            respuesta = pedirTexto(teclado, mensaje).trim().toLowerCase();

            if (!"s".equals(respuesta) && !"n".equals(respuesta)) {
                System.out.println(Colores.ROJO + "Opcion no válida, responde s o n" + Colores.RESET);
            }
        } while (!"s".equals(respuesta) && !"n".equals(respuesta));

        return "s".equals(respuesta);
    }

    //---------
    //Programaremos un pedirFecha sencillo, mas adelante vveremos ejercicios con las fechas

    public static LocalDate pedirFecha (Scanner teclado, String mensaje){
        System.out.print(mensaje);
        int anio = pedirEntero(teclado, "Año: ", 1900, LocalDate.now().getYear()); // Metodo now te da la fecha entera, dia mes año y el getYear te da el año
        int mes = pedirEntero(teclado, "Mes: ", 1, 12);
        int dia = pedirEntero(teclado, "Día: ", 1, 31);

        return LocalDate.of (anio, mes, dia); // Devolvemos objeto fecha
    }

    public static int pedirEntero (Scanner teclado, String mensaje, int min, int max){
        boolean valido = false;
        int valor = 0;

        // Mientras el dato introducido por el usuario no sea valido seguimos pidiendo el dato

        do { 
            valido = false;
            System.out.print(mensaje);

            // Con metodo hasNextInt() comprobamos que sea un valor entero. Más adelante usaremos excepciones

            if (teclado.hasNextInt()){
                valor = teclado.nextInt();
                teclado.nextLine(); //Limpiamos el salto de linea que deja nextInt

                if (valor >= min && valor <= max){
                    valido = true;
                } else {
                    System.out.println("El nº debe estar comprendido entre: " + min + " y " + max);
                }
            } else { // Escribio un valor que no era nº entero
                teclado.nextLine(); // Descata lo que el usuario escribiera
                System.out.println("Escriba un numero entero valido comprendido entre " + min + " y " + max);
            }
            
        } while (!valido);
        return valor;
    }


    
}
