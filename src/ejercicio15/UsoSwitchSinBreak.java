package ejercicio15;

public class UsoSwitchSinBreak {
    public static void main(String[] args) {
        int dia = 2;
        // Sin break, la ejecución sigue en los casos posteriores, incluido default.
        switch (dia) {
            case 1:
                System.out.println("Lunes");
            case 2:
                System.out.println("Martes");
            case 3:
                System.out.println("Miércoles");
            case 4:
                System.out.println("Jueves");
            case 5:
                System.out.println("Viernes");
            default:
                System.out.println("Otro día");
        }
    }
}
