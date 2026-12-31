package ejercicio08;

/**
 * Ejercicio 8, segunda práctica: Math.random, casting y redondeo.
 */
public class NumerosAleatorios {

    public static void main(String[] args) {

        // random no recibe argumentos y devuelve un double en [0, 1).
        double muestra = Math.random();
        double escalado = muestra * 100;

        // Se conserva una misma muestra para comparar las conversiones.
        int truncado = (int) escalado; // Puede valer de 0 a 99, ambos incluidos.
        long redondeadoDouble = Math.round(escalado); // Puede llegar a 100.
        int redondeadoFloat = Math.round((float) escalado);

        // El casting se aplica antes de multiplicar y convierte la muestra a 0.
        // Se deja este ejemplo para mostrar por qué los paréntesis importan.
        int conversionAntesDeMultiplicar = (int) muestra * 100;

        System.out.println("Muestra entre 0 y 1: " + muestra);
        System.out.println("Muestra multiplicada por 100: " + escalado);
        System.out.println("Entero por truncamiento: " + truncado);
        System.out.println("Entero por round(double): " + redondeadoDouble);
        System.out.println("Entero por round(float): " + redondeadoFloat);
        System.out.println("Casting antes de multiplicar: " + conversionAntesDeMultiplicar);
    }
}
