package ejercicio14;

import java.util.Scanner;

public class UsoSwitch2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce día de la semana");
        String dia_semana = entrada.nextLine();

        // Los días que producen el mismo resultado comparten una rama.
        String resultado = switch (dia_semana) {
            case "Lunes", "Martes", "Miércoles", "Jueves", "Viernes" -> "Laborable";
            case "Sábado", "Domingo" -> "Festivo";
            default -> {
                System.out.println("Procesando...");
                // yield entrega al switch el valor de este bloque.
                yield "Día no válido";
            }
        };
        System.out.println(resultado);
        entrada.close();
    }
}
