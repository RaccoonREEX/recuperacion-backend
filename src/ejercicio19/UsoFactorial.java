package ejercicio19;

import javax.swing.JOptionPane;

public class UsoFactorial {
    public static void main(String[] args) {
        String entrada = JOptionPane.showInputDialog("Introduce un número");
        if (entrada == null) {
            return;
        }
        int numero = Integer.parseInt(entrada);
        if (numero < 0 || numero > 20) {
            System.out.println("Introduce un entero entre 0 y 20");
            return;
        }

        // Para 0 el bucle no se ejecuta y se conserva el resultado inicial, 1.
        long resultado = 1L;
        for (int i = numero; i > 0; i--) {
            resultado *= i;
        }
        System.out.println("El factorial de " + numero + " es: " + resultado);
    }
}
