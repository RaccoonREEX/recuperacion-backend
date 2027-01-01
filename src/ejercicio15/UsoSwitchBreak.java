package ejercicio15;

public class UsoSwitchBreak {
    public static void main(String[] args) {
        int dia = 2;
        // Cada break evita que se impriman los días siguientes.
        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
            case 7:
                // Los dos casos comparten estas instrucciones.
                System.out.println("Fin de semana");
                break;
            default:
                System.out.println("Otro día");
        }
    }
}
