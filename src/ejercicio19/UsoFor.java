package ejercicio19;

import javax.swing.JOptionPane;

public class UsoFor {
    public static void main(String[] args) {
        String mail = JOptionPane.showInputDialog("Introduce email");
        if (mail == null) {
            return;
        }
        int arroba = 0;
        boolean punto = false;

        // De las arrobas importa el total. Del punto basta conocer su presencia.
        for (int i = 0; i < mail.length(); i++) {
            if (mail.charAt(i) == '@') {
                arroba++;
            }
            if (mail.charAt(i) == '.') {
                punto = true;
            }
        }

        if (arroba == 1 && punto) {
            System.out.println("Mail correcto");
        } else {
            System.out.println("Mail incorrecto");
        }
    }
}
