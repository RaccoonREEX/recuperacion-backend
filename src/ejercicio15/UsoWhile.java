package ejercicio15;

import javax.swing.JOptionPane;

public class UsoWhile {
    public static void main(String[] args) {
        String clave = "Lunes";
        String pass = "";

        // La cadena vacía hace que se pida la clave al menos una vez.
        while (!clave.equals(pass)) {
            pass = JOptionPane.showInputDialog("Introduce contraseña");
            if (pass == null) {
                return; // Cancelar permite salir sin acertar la clave.
            }
            if (!clave.equals(pass)) {
                System.out.println("Contraseña incorrecta");
            }
        }
        System.out.println("Acceso correcto");
    }
}
