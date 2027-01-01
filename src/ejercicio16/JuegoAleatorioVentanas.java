package ejercicio16;

import javax.swing.JOptionPane;

public class JuegoAleatorioVentanas {
    public static void main(String[] args) {
        int aleatorio = (int) (Math.random() * 100) + 1;
        int intentos = 0;
        int numeroUsuario = 0;

        while (intentos < 10 && numeroUsuario != aleatorio) {
            String respuesta = JOptionPane.showInputDialog("Introduce un número entre 1 y 100");
            if (respuesta == null) {
                return;
            }
            numeroUsuario = Integer.parseInt(respuesta);
            intentos++;

            // Solo damos una pista si todavía queda otra oportunidad.
            if (intentos < 10 && numeroUsuario != aleatorio) {
                JOptionPane.showMessageDialog(null, aleatorio > numeroUsuario ? "Más alto" : "Más bajo");
            }
        }

        // Comprobamos el acierto primero para admitir una victoria en el décimo intento.
        if (numeroUsuario == aleatorio) {
            JOptionPane.showMessageDialog(null, "Correcto. Lo has adivinado en " + intentos + " intentos");
        } else {
            JOptionPane.showMessageDialog(null, "Has agotado los 10 intentos. El número era " + aleatorio);
        }
    }
}
