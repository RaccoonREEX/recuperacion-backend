package ejercicio18;

import javax.swing.JOptionPane;

public class UsoForEmail {
    public static void main(String[] args) {
        String mail = JOptionPane.showInputDialog("Introduce email");
        if (mail == null) {
            return;
        }
        boolean arroba = false;

        // Una vez encontrada, la bandera se mantiene activa hasta el final.
        for (int i = 0; i < mail.length(); i++) {
            if (mail.charAt(i) == '@') {
                arroba = true;
            }
        }

        if (arroba) {
            System.out.println("Mail correcto");
        } else {
            System.out.println("Mail incorrecto");
        }
    }
}
