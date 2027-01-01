# Ejercicio 16. Adivinar un número del 1 al 100

[Vídeo 19 de Píldoras Informáticas](https://www.youtube.com/watch?v=P6i54QAODIQ)

[JuegoAleatorio.java](../src/ejercicio16/JuegoAleatorio.java) · [JuegoAleatorioVentanas.java](../src/ejercicio16/JuegoAleatorioVentanas.java)

## Partida por consola

`JuegoAleatorio` (0:30–26:20) elige un número al empezar. El producto de `Math.random()` por 100 se convierte a entero y después se suma 1. Convertir a entero antes de multiplicar produciría siempre 0.

Si la respuesta es 49, prueba 50, 25, 35, 45, 47 y 49. Primero aparece `Más bajo`, después cuatro pistas `Más alto` y al final `Correcto. Lo has adivinado en 6 intentos`. El contador incluye la jugada ganadora.

## Reto con ventanas

`JuegoAleatorioVentanas` (26:30–28:40) pide y muestra los datos mediante `JOptionPane`. El tope es de diez intentos. Acertar en el décimo cuenta como victoria. Si fallas diez veces, aparece el aviso con la solución. Cancelar termina la partida.

Para comprobar el límite sin depender del azar, introduce 0 diez veces. Para jugar, elige enteros del 1 al 100.

## Compilar y ejecutar

Desde la raíz del proyecto con JDK 17, ejecuta el comando de compilación y elige la clase que quieras probar.

```sh
javac -encoding UTF-8 -d build src/ejercicio16/JuegoAleatorio.java src/ejercicio16/JuegoAleatorioVentanas.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio16.JuegoAleatorio
java "-Dfile.encoding=UTF-8" -cp build ejercicio16.JuegoAleatorioVentanas
```

Las clases que usan `JOptionPane` necesitan un escritorio gráfico.
