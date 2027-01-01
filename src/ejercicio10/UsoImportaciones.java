package ejercicio10;

// El vídeo compara import java.util.Scanner; con esta importación bajo demanda.
// El asterisco permite usar nombres de tipos de java.util, sin incluir subpaquetes.
import java.util.*;

/** Declaraciones utilizadas para practicar la resolución de nombres de tipos. */
public class UsoImportaciones {
    public static void main(String[] args) {
        // String y System pertenecen a java.lang: no requieren import explícito.
        String saludo = "Hola";

        // Como en el vídeo, solo se declaran las variables, sin crear objetos.
        // No se leen datos ni se programa ninguna tarea con Timer todavía.
        Scanner entrada;
        Timer z;

        // No se pueden leer entrada ni z hasta asignarles un valor.
        // El IDE puede advertir que no se utilizan: eso no impide compilar.
        System.out.println(saludo);
    }
}
