package ejercicio11;

import java.util.Scanner;

/** Lee nombre y edad por la entrada estándar y muestra un saludo. */
public class EntradaDatos {
    public static void main(String[] args) {
        // new llama al constructor. System.in es el flujo de entrada estándar,
        // normalmente el teclado; también puede recibir datos redirigidos.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce tu nombre, por favor:");
        // nextLine devuelve una línea de texto, incluidos sus espacios,
        // sin incluir el separador de línea que se consume al pulsar Enter.
        String nombreUsuario = entrada.nextLine();

        System.out.println("Introduce tu edad, por favor:");
        // nextInt devuelve un int. Se espera que el usuario escriba un entero.
        int edad = entrada.nextInt();

        // Las instrucciones se ejecutan en orden. Cada lectura espera los datos
        // que necesita antes de que el programa continúe con la siguiente línea.
        System.out.println("Hola " + nombreUsuario);
        System.out.println("Tienes " + edad + " años");

        // Al terminar cerramos el Scanner. Esto también cierra System.in;
        // este programa independiente ya no vuelve a utilizar la entrada.
        entrada.close();
    }
}
