package ejercicio16;

import java.util.Scanner;

public class JuegoAleatorio {
    public static void main(String[] args) {
        // El cast se aplica al producto, que puede tomar valores desde 0 hasta antes de 100.
        int aleatorio = (int) (Math.random() * 100) + 1;
        Scanner entrada = new Scanner(System.in);
        int intentos = 0;
        int numeroUsuario = 0;

        // El valor inicial 0 queda fuera del intervalo de respuestas posibles.
        while (aleatorio != numeroUsuario) {
            intentos++;
            System.out.println("Introduce un número entre 1 y 100");
            numeroUsuario = entrada.nextInt();

            if (aleatorio > numeroUsuario) {
                System.out.println("Más alto");
            } else if (aleatorio < numeroUsuario) {
                System.out.println("Más bajo");
            }
        }

        System.out.println("Correcto. Lo has adivinado en " + intentos + " intentos");
        entrada.close();
    }
}
