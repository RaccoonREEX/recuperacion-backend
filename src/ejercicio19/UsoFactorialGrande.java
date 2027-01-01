package ejercicio19;

import javax.swing.JOptionPane;
import java.math.BigInteger;

public class UsoFactorialGrande {
    public static void main(String[] args) {
        String entrada = JOptionPane.showInputDialog("Introduce un número");
        if (entrada == null) {
            return;
        }
        int numero = Integer.parseInt(entrada);
        if (numero < 0) {
            System.out.println("Introduce un entero no negativo");
            return;
        }

        // Para 0 el bucle no se ejecuta y se conserva el resultado inicial, 1.
        BigInteger resultado = BigInteger.ONE;
        for (int i = numero; i > 0; i--) {
            // multiply devuelve otro BigInteger. Hay que conservarlo.
            resultado = resultado.multiply(BigInteger.valueOf(i));
        }
        System.out.println("El factorial de " + numero + " es: " + resultado);
    }
}
