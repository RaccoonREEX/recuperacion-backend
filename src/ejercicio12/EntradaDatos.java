package ejercicio12;

import java.util.Scanner;

public class EntradaDatos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce tu edad, por favor");
        int edad = entrada.nextInt();

        // nextInt deja pendiente el final de la línea de la edad.
        // Lo consumimos antes de leer el nombre completo en la línea siguiente.
        entrada.nextLine();
        System.out.println("Introduce tu nombre, por favor");
        String nombre_usuario = entrada.nextLine();

        System.out.println("Hola " + nombre_usuario);
        System.out.println("Tienes " + edad + " años");
        entrada.close();
    }
}
