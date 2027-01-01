package ejercicio20;

public class UsoArrays {
    public static void main(String[] args) {
        // Se reservan cinco posiciones, numeradas desde 0 hasta 4.
        int[] miArray = new int[5];
        miArray[0] = 5;
        miArray[1] = 15;
        miArray[2] = 51;
        miArray[3] = 53;
        miArray[4] = 95;

        // El índice 3 identifica el cuarto elemento, no el tercero.
        System.out.println("Cuarto elemento: " + miArray[3]);

        // El for sustituye cinco instrucciones de impresión independientes.
        // La condición impide acceder al índice 5, que queda fuera del array.
        for (int i = 0; i < 5; i++) {
            System.out.println("Valor del índice " + i + " = " + miArray[i]);
        }
    }
}
