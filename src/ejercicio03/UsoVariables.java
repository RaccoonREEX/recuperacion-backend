package ejercicio03;

/*
 * Ejercicio 3. Práctica del vídeo 6: declarar variables, usar var y comentar.
 * Cada bloque conserva una de las variantes que se prueban en la lección.
 */
public class UsoVariables {

    public static void main(String[] args) {

        // Primero se declara el tipo y después se asigna el primer valor.
        byte edad;
        edad = 17;
        System.out.println("Edad declarada antes de inicializar: " + edad);

        // La misma operación puede escribirse en una sola instrucción.
        byte edadEnUnaLinea = 17;
        System.out.println("Edad inicializada al declarar: " + edadEnUnaLinea);

        // Con var es obligatorio incluir el inicializador en la declaración.
        // El literal 17 hace que el compilador infiera int, no byte.
        var edadInferida = 17;
        edadInferida = 35;
        System.out.println("Edad inferida despues del cambio: " + edadInferida);

        /*
         * Estas instrucciones se ejecutan en orden.
         * La primera impresión muestra 17. Cambiar la variable después no
         * modifica el texto que ya se escribió en la consola.
         */
        var edadAntesDeCambio = 17;
        System.out.println("Valor impreso antes del cambio: " + edadAntesDeCambio);
        edadAntesDeCambio = 35;
        System.out.println("Valor almacenado al terminar: " + edadAntesDeCambio);

        // Ejemplos incorrectos para probar por separado y volver a comentar:
        // var sinInicializar; // var necesita un valor inicial en esta declaración.
        // byte otraEdad;
        // System.out.println(otraEdad); // La variable local aún no tiene valor.

        // Java distingue mayúsculas: edad y Edad serían identificadores distintos.
    }
}
