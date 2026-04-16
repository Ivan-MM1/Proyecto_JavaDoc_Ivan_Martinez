package Proyecto;

/**
 * Clase principal para probar el fucionamiento de la clase punto
 * @author Ivan
 * @version 1.0
 * @since 16-04-2026
 */

public class PrincipalPunto {

    private String nombreApp = "Prueba de Puntos";
    private String version = "1.0";


    /**
     * Metodo de entrada al programa para realizar diversas pruebas a la clase punto
     * @param args argumentos de la linea de comandos
     */

    public static void main(String[] args) {


        Punto punto1 = new Punto(5, 0);

        System.out.println("Punto 1. X: " + punto1.getCoordX());
        System.out.println("Punto 1. Y: " + punto1.getCoordY());

        System.out.println("(muevo la coordX del primer punto...)");
        //punto1.coordX += 5;//¿cómo se haría esto con metodo set?
        punto1.setCoordX(punto1.getCoordX() + 5);

        System.out.println("Punto 1. X: " + punto1.getCoordX());
        System.out.println("Punto 1. Y: " + punto1.getCoordY());

        Punto punto2 = new Punto(3, 7);
        Punto punto3 = new Punto(-5, 20);

        System.out.println("Punto2:");
        punto2.imprime();
        System.out.println("Punto 3:");
        punto3.imprime();
        punto2.desplaza(-3, 3);
        System.out.println("Punto2:");
        punto2.imprime();

        System.out.println("Probamos la distancia entre puntos...");
        Punto punto4 = new Punto(-3, 3);
        Punto punto5 = new Punto(9, -2);
        punto4.imprime();
        punto5.imprime();
        System.out.println("La distancia entre los dos puntos es: "
                + punto4.distancia(punto5));


        System.out.println("GENERACION DE PUNTO ALEATORIO");
        Punto aleatorio = Punto.creaPuntoAleatorio();
        aleatorio.imprime();

    }


    /**
     * Devuelve la version de la aplicacion
     * @return String con la version actual
     */

    public String getVersion(){
        return version;
    }


    /**
     * Metodo para imprimir las coordenadas
     * @deprecated Este metodo es obsoleto, use el metodo imprime() de la clase Punto
     * @param unPunto El objeto punto que se quiere mostar
     * @see Punto#imprime()
     */
    @Deprecated
    public static void imprimirPunto(Punto unPunto){
        System.out.println("(" + unPunto.getCoordX() + ", " + unPunto.getCoordY() + ")");
    }

}