package ejercicio07;

/**
 * Ejercicio 7. Prácticas de Math y casting del vídeo 10.
 */
public class UsoMath {

    public static void main(String[] args) {

        // sqrt recibe double; el literal int 9 se convierte automáticamente.
        // Su resultado siempre es double, aunque su valor sea un entero exacto.
        double raizNueve = Math.sqrt(9);
        System.out.println("Raiz de 9 conservada como double: " + raizNueve);

        // El casting explícito convierte 3.0 a 3 para guardarlo en un int.
        int raizNueveEntera = (int) Math.sqrt(9);
        System.out.println("Raiz de 9 convertida a int: " + raizNueveEntera);
        // int incorrecta = Math.sqrt(9); // No compila: double no se asigna así a int.

        // La raíz de 10 permite observar qué información se pierde al convertir.
        double raizDiez = Math.sqrt(10);
        int raizDiezEntera = (int) raizDiez;
        System.out.println("Raiz de 10 conservada como double: " + raizDiez);
        System.out.println("Raiz de 10 convertida a int: " + raizDiezEntera);

        // Para este valor, convertir a int elimina la fracción; no redondea a 10.
        double decimal = 9.5698;
        int parteEntera = (int) decimal;
        System.out.println("9.5698 convertida a int: " + parteEntera);

        // pow utiliza dos argumentos: primero la base y después el exponente.
        // Los literales 5 y 3 se convierten a double para llamar al método.
        double potencia = Math.pow(5, 3);
        System.out.println("5 elevado al cubo como double: " + potencia);

        // 125.0 es representable como int y en este caso no se pierde fracción.
        int potenciaEntera = (int) potencia;
        System.out.println("Potencia convertida a int: " + potenciaEntera);
    }
}
