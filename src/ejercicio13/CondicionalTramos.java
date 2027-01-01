package ejercicio13;

import java.util.Scanner;

public class CondicionalTramos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce tu edad, por favor");
        int edad = entrada.nextInt();

        // Al llegar a cada else if ya se han descartado los tramos anteriores.
        if (edad <= 18) {
            System.out.println("Eres muy joven");
        } else if (edad <= 35) {
            System.out.println("Eres joven");
        } else if (edad <= 60) {
            System.out.println("Eres maduro");
        } else if (edad <= 90) {
            System.out.println("Cuídate");
        } else {
            System.out.println("Dónde vas con esa edad!!!");
        }
        entrada.close();
    }
}
