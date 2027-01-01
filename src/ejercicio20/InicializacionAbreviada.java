package ejercicio20;

public class InicializacionAbreviada {
    public static void main(String[] args) {
        // Las llaves permiten crear el array y darle valores en una sola línea.
        // A los cinco valores iniciales se añaden los cinco citados al final
        // de la demostración de length: 105, 1, 2, 7 y 7005.
        int[] miArray = {5, 15, 51, 53, 95, 105, 1, 2, 7, 7005};

        // length es una propiedad: no lleva paréntesis como String.length().
        // Indica la cantidad de elementos; el último índice es length - 1.
        System.out.println("Longitud: " + miArray.length);

        // Este límite se adapta a los valores incluidos en el inicializador.
        for (int i = 0; i < miArray.length; i++) {
            System.out.println("Valor del índice " + i + " = " + miArray[i]);
        }
    }
}
