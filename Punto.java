package Proyecto;

import java.util.Random;

/**
 * Representa un punto en un lpano cartesiano de dos dimensiones
 * @author Ivan
 * @version 1.0
 * @since 16-04-2026
 */

public class Punto {

    private int coordX;
    private int coordY;

    /**
     * Constructor para crear un punto con coordenadas especificas
      * @param nuevaX valor para las coordenadas x
     * @param nuevaY valor para las coordenadas y
     */


    public Punto(int nuevaX, int nuevaY){
        this.coordX = nuevaX;
        this.coordY = nuevaY;
    }


    /**
     * Crea un nuevo punto con coordenadas aleatorias entre el -100 y 100
     * @return Un objeto punto con valores aleatorios
     */
    public static Punto creaPuntoAleatorio(){
        //generar x e y aleatorios entre -100 y 100
        int xAleatoria, yAleatoria;
        Random aleat = new Random();
        xAleatoria = aleat.nextInt(-100, 101);
        yAleatoria = aleat.nextInt(-100, 101);
        //crear el nuevo objeto con esas coordenadas
        Punto puntoAleatorio = new Punto(xAleatoria, yAleatoria);
        //devolver el objeto
        return puntoAleatorio;
    }

    /**
     * Indica si el punto actual es menor o igual en ambas coordenadas que otro
     * @param otro punto con el que se compara
     * @return true si es menor en x e y; false en caso de lo contrario.
     */

    public boolean esMenorA(Punto otro){
        return (this.coordX <= otro.getCoordX()
                && this.coordY <= otro.getCoordY());
    }


    /**
     * obtiene la coordenada x del punto
     * @return valor entero de la coordenada x
     */


    public int getCoordX() {
        return coordX;
    }

    /**
     * Establece un nuevo valor para la coordenada x
     * @param coordX El nuevo valor entero para la coordenada x
     * @throws IllegalArgumentException si la coordenada es mayor a 100 y menor a -100
     */


    public void setCoordX(int coordX) {
        if (coordX > 100 || coordX < -100) {
            throw new IllegalArgumentException("Coordenada fuera del rango permitido (-100 a 100");
        }
        this.coordX = coordX;
    }

    /**
     * Obtiene el valor de la coordenada y del punto
     * @return el valor de la coordenada y
     */

    public int getCoordY() {
        return coordY;
    }

    /**
     * Establece un nuevo valor para la coordenada y
     * @param coordY El nuevo valor entero para la coordenada y
     * @throws IllegalArgumentException si la coordenada es mayor a 100 o menor a -100
     */

    public void setCoordY(int coordY) {
        if (coordY > 100 || coordY < -100) {
            throw new IllegalArgumentException("Coordenada Y fuera del rango (-100 a 100)");
        }
        this.coordY = coordY;
    }

    /**
     * Imprime por pantalla las coordenadas del punto con el formato(x,y)
     */

    public void imprime(){
        System.out.println(String.format("(%d, %d)", this.coordX, this.coordY));
    }

    /**
     * Modifica simultaneamente ambas coordenadas del punto con el formato (x,y)
     * @param nuevaX Nueva ubicacion en el eje x
     * @param nuevaY Nueva ubicacion en el eje y
     */

    // Modifica ambas coordenadas. Es como un setter doble.
    public void setXY(int nuevaX, int nuevaY){
        this.coordX = nuevaX;
        this.coordY = nuevaY;
    }

    /**
     * Desplaza el punto una cantidad determinada en ambos ejes
     * @param dx Cantidad determinada de unidades a desplazar en el eje x
     * @param dy Cantidad determinada de unidades a desplazar en el eje y
     */

    // Desplaza el punto la cantidad (dx,dy) indicada.
    public void desplaza(int dx, int dy){
        this.coordX += dx;
        this.coordY += dy;
    }


    /**
     * Calcula y devuelve la distancia entre el punto actual y otro punto
     * @param otro el punto al que se quiere calcular la distancia
     * @return la distancia entre los dos puntos
     */
    public int distancia(Punto otro){
        int resultadoDistancia = 0;

        int restaX = Math.abs(this.coordX - otro.getCoordX());
        int restaY = Math.abs(this.coordY - otro.getCoordY());

        double cuadradoRestasX = Math.pow(restaX, 2);
        double cuadradoRestasY = Math.pow(restaY, 2);
        double raizCuadradaRestas = Math.sqrt( cuadradoRestasX + cuadradoRestasY);

        resultadoDistancia = (int) raizCuadradaRestas;

        return resultadoDistancia;
    }
}