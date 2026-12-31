package ejercicio02;

/**
 * Ejercicio 2. Tipos primitivos, inicialización e inferencia de tipos.
 * Reúne ejemplos explicados en el vídeo 5 del curso.
 */
public class TiposYVariables {

    public static void main(String[] args) {

        // El valor 35 cabe en los cuatro tipos enteros, pero sus rangos difieren.
        byte edadByte = 35;
        short edadShort = 35;
        int edadInt = 35;
        long edadLong = 35L; // L indica que el literal es de tipo long.

        // F distingue un literal float; un decimal sin sufijo es double.
        float aproximacionPi = 3.1415927F;
        double decimal = 5.5;

        // char usa comillas simples y boolean solo admite true o false.
        char letra = 'b';
        boolean condicion = true;

        System.out.println("byte: " + edadByte);
        System.out.println("short: " + edadShort);
        System.out.println("int: " + edadInt);
        System.out.println("long: " + edadLong);
        System.out.println("float: " + aproximacionPi);
        System.out.println("double: " + decimal);
        System.out.println("char: " + letra);
        System.out.println("boolean: " + condicion);

        // Declarar y asignar el primer valor son pasos diferentes.
        int salario;
        salario = 3500;

        // Una variable local debe estar inicializada antes de leer su valor.
        int salarioConAumento = salario + 500;
        System.out.println("Salario inicial: " + salario);
        System.out.println("Salario con aumento: " + salarioConAumento);

        // Desde Java 10, var deja que el compilador deduzca el tipo del valor.
        var numero = 10;       // Se infiere int.
        var decimalInferido = 5.5; // Se infiere double.
        var texto = "Hola";    // Se infiere String; String no es un tipo primitivo.
        var letraNif = 'w';    // Se infiere char.
        var edadInferida = 35; // Se infiere int, aunque 35 también quepa en byte.

        // Puede cambiar el valor, siempre que sea compatible con el tipo inferido.
        edadInferida = 36;
        // edadInferida = 5.5; // No compila: no se puede asignar double a int así.

        System.out.println("Numero inferido (int): " + numero);
        System.out.println("Decimal inferido (double): " + decimalInferido);
        System.out.println("Texto inferido (String): " + texto);
        System.out.println("Letra inferida (char): " + letraNif);
        System.out.println("Edad tras cambiar su valor: " + edadInferida);
    }
}
