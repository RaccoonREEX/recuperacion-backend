package ejercicio08;

import java.math.BigInteger;

/**
 * Ejercicio 8, primera práctica: potencias y métodos de Math del vídeo 11.
 */
public class MetodosMath {

    public static void main(String[] args) {

        int potenciaPequena = (int) Math.pow(5, 3);
        System.out.println("5 al cubo como int: " + potenciaPequena);

        // Esta potencia desborda incluso el rango de double y produce Infinity.
        double potenciaFueraDeRango = Math.pow(25, 321);
        System.out.println("Math.pow(25, 321) como double: " + potenciaFueraDeRango);

        // Convertir Infinity a int produce Integer.MAX_VALUE, no la potencia.
        int limitePrimero = (int) potenciaFueraDeRango;
        int limiteSegundo = (int) Math.pow(25, 560);
        System.out.println("Conversion de 25^321 a int: " + limitePrimero);
        System.out.println("Conversion de 25^560 a int: " + limiteSegundo);

        // BigInteger representa esta potencia entera sin el límite de int/long.
        // valueOf crea la base y pow se invoca sobre ese objeto con el exponente.
        BigInteger base = BigInteger.valueOf(25);
        int exponente = 321;
        BigInteger potenciaExacta = base.pow(exponente);
        System.out.println("25 elevado a 321 con BigInteger: " + potenciaExacta);

        // Las sobrecargas de round tienen distintos parámetros y retornos.
        long redondeoDouble = Math.round(3.8);
        int redondeoFloat = Math.round(3.8F);
        System.out.println("round con double 3.8: " + redondeoDouble);
        System.out.println("round con float 3.8: " + redondeoFloat);

        int absoluto = Math.abs(-45);
        int mayor = Math.max(3, 7);
        System.out.println("Valor absoluto de -45: " + absoluto);
        System.out.println("Mayor entre 3 y 7: " + mayor);
    }
}
