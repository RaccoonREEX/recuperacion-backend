package ejercicio04;

/**
 * Ejercicio 4. Prácticas de operadores del vídeo 7.
 */
public class Operadores {

    public static void main(String[] args) {

        // El valor inicial 0 permite utilizar esta variable local desde aquí.
        int edadInicial = 0;
        double mediaEdad = edadInicial / 5;
        edadInicial = 19;

        // mediaEdad conserva el resultado calculado antes de cambiar edadInicial.
        System.out.println("Media calculada con edad inicial 0: " + mediaEdad);

        // Cada variante parte de 15 para comparar los operadores por separado.
        int edad = 15;
        edad++;
        System.out.println("15 con incremento de uno: " + edad);

        edad = 15;
        edad--;
        System.out.println("15 con decremento de uno: " + edad);

        edad = 15;
        edad += 10;
        System.out.println("15 con aumento de diez: " + edad);

        // La forma desarrollada vuelve a sumar 10: ahora el valor pasa a 35.
        edad = edad + 10;
        System.out.println("Tras sumar otros diez: " + edad);

        // El operador % obtiene el resto, no el cociente de una división.
        System.out.println("Resto de 6 entre 3: " + (6 % 3));
        double numeroUno = 7;
        double numeroDos = 3;
        System.out.println("Resto de 7.0 entre 3.0: " + (numeroUno % numeroDos));

        // Primero se divide entre int y luego se convierte el resultado a double.
        int dividendo = 5;
        int divisor = 2;
        double resultadoEntero = dividendo / divisor;
        System.out.println("5 entre 2, operandos int: " + resultadoEntero);

        // Con un operando double, la operación conserva la parte fraccionaria.
        double divisorDecimal = 2;
        double resultadoDecimal = dividendo / divisorDecimal;
        System.out.println("5 entre 2.0, operando double: " + resultadoDecimal);

        // Una cadena vacía también es un valor inicial válido.
        String nombre = "";
        nombre = "Juan tiene ";

        // Al aparecer texto, + concatena las partes en lugar de sumar números.
        System.out.println(nombre + edadInicial + " años");
    }
}
