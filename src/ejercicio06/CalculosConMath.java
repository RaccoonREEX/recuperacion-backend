package ejercicio06;

/**
 * Ejercicio 6. Ejemplos del vídeo 9: promoción de tipos y consulta de Math.
 */
public class CalculosConMath {

    public static void main(String[] args) {

        // La asignación encadenada se evalúa de derecha a izquierda.
        int a, b, c;
        a = b = c = 4;
        System.out.println("Asignacion encadenada: a=" + a + ", b=" + b + ", c=" + c);

        byte numeroUno = 15;
        byte numeroDos = 25;

        // En esta suma los operandos byte se promocionan a int.
        int suma = numeroUno + numeroDos;
        System.out.println("Suma guardada en int: " + suma);
        // byte incorrecto = numeroUno + numeroDos; // No compila: la suma es int.

        // El casting afecta a la suma completa, por eso se usan dos paréntesis.
        // En este ejemplo 40 cabe en byte; el casting no comprueba el rango.
        byte resultadoByte = (byte) (numeroUno + numeroDos);
        System.out.println("Suma convertida a byte: " + resultadoByte);

        // Esta inspección usa objetos envolventes para mostrar el tipo.
        // Los primitivos no tienen un método getClass propio.
        System.out.println("Envolvente de numeroUno: "
                + ((Object) numeroUno).getClass().getSimpleName());
        System.out.println("Envolvente de numeroDos: "
                + ((Object) numeroDos).getClass().getSimpleName());
        System.out.println("Envolvente de la suma: "
                + ((Object) (numeroUno + numeroDos)).getClass().getSimpleName());

        // La API declara sqrt como public static double sqrt(double a).
        // Math indica la clase; 9.0 es el argumento; se devuelve un double.
        double raiz = Math.sqrt(9.0);
        System.out.println("Raiz cuadrada de 9.0: " + raiz);

        // También se admite 9: el int se convierte implícitamente a double.
        double raizConEntero = Math.sqrt(9);
        System.out.println("Raiz cuadrada con argumento int: " + raizConEntero);
    }
}
