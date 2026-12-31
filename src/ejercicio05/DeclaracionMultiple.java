package ejercicio05;

/**
 * Ejercicio 5, primera práctica: declaraciones múltiples del vídeo 8.
 */
public class DeclaracionMultiple {

    public static void main(String[] args) {

        // Las tres variables son int. Aquí todavía no reciben un valor.
        int operadorUno, operadorDos, resultado;
        operadorUno = 7;
        operadorDos = 9;
        resultado = operadorUno + operadorDos;
        System.out.println("Suma con inicializacion separada: " + resultado);

        // También se pueden declarar e inicializar en una sola instrucción.
        int primerOperando = 7, segundoOperando = 9,
                suma = primerOperando + segundoOperando;
        System.out.println("Suma con inicializacion conjunta: " + suma);

        // Solo b recibe el valor 10: el inicializador no se aplica a a.
        int a, b = 10;
        System.out.println("b al declarar: " + b);
        // System.out.println(a); // No compila: a aún no está inicializada.

        a = 10;
        b = 15; // Una variable que no es final puede cambiar su valor.
        System.out.println("a despues de inicializar: " + a);
        System.out.println("b despues de cambiar: " + b);
    }
}
