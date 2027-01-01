package ejercicio10;

/** Concatenar y reasignar no modifica el contenido de un String existente. */
public class InmutabilidadString {
    public static void main(String[] args) {
        String saludo = "Hola";
        // Se conserva una referencia para observar después el texto original.
        String original = saludo;
        System.out.println(saludo);

        // La concatenación produce otro String y saludo pasa a referenciarlo.
        saludo = saludo + " Mundo cruel";
        System.out.println(saludo);

        // La variable puede reasignarse aunque cada objeto String sea inmutable.
        saludo = saludo + " Hasta luego";
        System.out.println(saludo);
        System.out.println("Referencia original: " + original);
    }
}
