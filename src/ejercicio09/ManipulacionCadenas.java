package ejercicio09;

/** Prácticas de String del vídeo enlazado en la lección 12 del curso. */
public class ManipulacionCadenas {
    public static void main(String[] args) {
        // String es una clase. Sus literales se escriben con comillas dobles.
        String nombre = "Juan";
        int longitud = nombre.length();
        System.out.println("Longitud guardada: " + longitud);
        System.out.println("Longitud directa: " + nombre.length());
        System.out.println("Mi nombre tiene " + nombre.length() + " letras");

        // Estos métodos son de instancia: se invocan sobre nombre, no sobre String.
        // Los índices empiezan en cero; charAt devuelve un char.
        System.out.println("Primera letra de Juan: " + nombre.charAt(0));
        System.out.println("Letra en el indice 2: " + nombre.charAt(2));
        System.out.println("Ultima letra de Juan: " + nombre.charAt(3));

        nombre = "Francisco";
        // El índice fijo 3 ya no identifica la última letra: devuelve la n.
        System.out.println("Francisco con indice fijo 3: " + nombre.charAt(3));

        // Ejercicio propuesto: obtener la última letra sin fijar el índice.
        // Una cadena de longitud 9 tiene índices desde 0 hasta 8.
        System.out.println("Ultima letra de Francisco: "
                + nombre.charAt(nombre.length() - 1));
        nombre = "Ana";
        System.out.println("Ultima letra de Ana: "
                + nombre.charAt(nombre.length() - 1));
        // Se presupone texto no vacío. Con "", length()-1 sería -1 y fallaría.

        String frase = "Hoy es un estupendo día para aprender a programar en Java";
        // El inicio se incluye y el final se excluye; el segundo número no es
        // una cantidad de letras. Los espacios también ocupan una posición.
        System.out.println("substring(4, 5): " + frase.substring(4, 5));
        String subcadena = frase.substring(4, 6);
        System.out.println("substring(4, 6): " + subcadena);
        System.out.println("Hoy " + subcadena + " viernes");
        System.out.println("substring(4): " + frase.substring(4));

        String alumno1 = "David";
        String alumno2 = "David";
        System.out.println("David y David con equals: " + alumno1.equals(alumno2));
        alumno2 = "david";
        System.out.println("David y david con equals: " + alumno1.equals(alumno2));
        System.out.println("David y david ignorando mayusculas: "
                + alumno1.equalsIgnoreCase(alumno2));
        alumno2 = "dAvId";
        System.out.println("David y dAvId ignorando mayusculas: "
                + alumno1.equalsIgnoreCase(alumno2));

        // Para comparar el contenido se usa equals o equalsIgnoreCase.
        // El operador == aplicado a objetos compara referencias.
    }
}
