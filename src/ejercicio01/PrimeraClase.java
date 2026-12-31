package ejercicio01;

/**
 * Ejercicio 1. Estructura básica de una aplicación de consola.
 * Corresponde al vídeo 4 del curso de Java de Píldoras Informáticas.
 */
public class PrimeraClase {

    // La JVM utiliza este método como punto de entrada al ejecutar esta clase.
    // public: permite que el lanzador de Java acceda al método.
    // static: permite ejecutarlo sin crear un objeto de PrimeraClase.
    // void: indica que este método no devuelve un valor.
    // String[] args: recibe los argumentos que se escriban al lanzar el programa.
    public static void main(String[] args) {

        // System es una clase de la biblioteca de Java y out es su salida estándar.
        // println muestra el texto entre comillas y añade un salto de línea.
        // El punto y coma finaliza esta instrucción.
        System.out.println("Hola mundo");

    } // Esta llave cierra el bloque del método main.

} // Esta llave cierra el bloque de la clase PrimeraClase.
