package ejercicio12;

import javax.swing.*;

public class EntradaDatos2 {
    public static void main(String[] args) {
        String nombre_usuario = JOptionPane.showInputDialog("Introduce tu nombre, por favor");
        // Los diálogos devuelven texto incluso cuando se escriben cifras.
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Introduce la edad"));
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Introduce tu salario"));

        // Los paréntesis permiten sumar antes de concatenar con el mensaje.
        System.out.println("Te llamas " + nombre_usuario + " y el año que viene tendrás "
                + (edad + 1) + " años. Y tienes un salario de: " + salario);
    }
}
