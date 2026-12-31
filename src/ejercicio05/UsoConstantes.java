package ejercicio05;

/**
 * Ejercicio 5, segunda práctica: constantes y conversión de pulgadas a cm.
 */
public class UsoConstantes {

    // Ejemplo de constante de clase presentado al final de la lección.
    // static permite utilizarla desde main; final impide reasignar su valor.
    private static final double PI = 3.1416;

    public static void main(String[] args) {

        // Una variable local final puede declararse y recibir su valor después,
        // siempre que se le asigne una sola vez antes de utilizarla.
        final int ejemplo;
        ejemplo = 9;
        System.out.println("Constante local: " + ejemplo);
        // ejemplo = 10; // No compila: ejemplo ya tiene su valor definitivo.

        // Cada pulgada equivale a 2.54 cm. El factor no debe cambiar.
        final double CENTIMETROS_POR_PULGADA = 2.54;
        int pulgadas = 7;
        double centimetros = pulgadas * CENTIMETROS_POR_PULGADA;
        System.out.println(pulgadas + " pulgadas equivalen a " + centimetros + " cm");

        // La operación inversa utiliza el mismo factor, pero divide.
        double pulgadasRecuperadas = centimetros / CENTIMETROS_POR_PULGADA;
        System.out.println("Conversion inversa: " + pulgadasRecuperadas + " pulgadas");

        System.out.println("Aproximacion de pi: " + PI);
        // CENTIMETROS_POR_PULGADA = 7.58; // No se puede reasignar una constante.
    }
}
