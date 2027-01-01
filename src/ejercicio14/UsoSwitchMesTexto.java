package ejercicio14;

import java.util.Scanner;

public class UsoSwitchMesTexto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el nombre del mes, por favor");
        String nombre_mes = entrada.nextLine();

        // Cada break termina el switch tras imprimir una sola coincidencia.
        switch (nombre_mes) {
            case "Enero":
                System.out.println(1);
                break;
            case "Febrero":
                System.out.println(2);
                break;
            case "Marzo":
                System.out.println(3);
                break;
            case "Abril":
                System.out.println(4);
                break;
            case "Mayo":
                System.out.println(5);
                break;
            case "Junio":
                System.out.println(6);
                break;
            case "Julio":
                System.out.println(7);
                break;
            case "Agosto":
                System.out.println(8);
                break;
            case "Septiembre":
                System.out.println(9);
                break;
            case "Octubre":
                System.out.println(10);
                break;
            case "Noviembre":
                System.out.println(11);
                break;
            case "Diciembre":
                System.out.println(12);
                break;
            default:
                System.out.println("Nombre de mes incorrecto");
        }
        entrada.close();
    }
}
