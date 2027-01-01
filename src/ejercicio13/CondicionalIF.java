package ejercicio13;

import java.util.Scanner;

public class CondicionalIF {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce tu edad, por favor");
        int edad = entrada.nextInt();

        // El valor límite, 18, entra en la primera rama.
        if (edad >= 18)
            System.out.println("Eres mayor de edad");
        else
            System.out.println("Eres menor de edad");

        entrada.close();
    }
}
