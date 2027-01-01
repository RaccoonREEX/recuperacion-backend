package ejercicio17;

import javax.swing.JOptionPane;

public class PesoIdeal {
    public static void main(String[] args) {
        String genero = "";
        int pesoIdeal = 0;
        do {
            genero = JOptionPane.showInputDialog("Introduce tu genero (H/M)");
            if (genero == null) {
                return;
            }
            // Repetimos solo si la respuesta no coincide con ninguna de las dos letras.
        } while (!genero.equalsIgnoreCase("H") && !genero.equalsIgnoreCase("M"));

        String respuesta = JOptionPane.showInputDialog("Introduce altura en cm");
        if (respuesta == null) {
            return;
        }
        int altura = Integer.parseInt(respuesta);

        // Fórmulas simplificadas de la práctica de bucles.
        if (genero.equalsIgnoreCase("H")) {
            pesoIdeal = altura - 110;
        } else {
            pesoIdeal = altura - 120;
        }
        System.out.println("Tu peso ideal es: " + pesoIdeal);
    }
}
