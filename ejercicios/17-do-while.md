# Ejercicio 17. Primera iteración con do-while

[Vídeo 20 de Píldoras Informáticas](https://www.youtube.com/watch?v=4UltwVkrAYk)

[JuegoAleatorio.java](../src/ejercicio17/JuegoAleatorio.java) · [PesoIdeal.java](../src/ejercicio17/PesoIdeal.java)

## Juego del 0 al 99

En `JuegoAleatorio` (2:40–10:50) se quita el `+ 1` del ejercicio 16. Si el número secreto es 0 y se compara con un 0 inicial antes de pedir datos, el juego terminaría sin hacer preguntas. El `do-while` comprueba la condición después de leer un intento.

Con el secreto 92, la secuencia 0, 50, 75, 85, 95, 91, 93 y 92 da ocho intentos. Para contrastar ambos bucles, compara esta clase con la [versión anterior](../src/ejercicio16/JuegoAleatorio.java).

## Validar H o M

`PesoIdeal` (11:00–26:40) usa dos comparaciones unidas por `&&`. Se repite la pregunta cuando fallan ambas. Prueba `hombre` y después `h` para comprobarlo. Cancelar permite salir.

| Entrada | Altura en cm | Resultado de la fórmula |
| --- | --- | --- |
| h | 182 | 72 |
| M | 182 | 62 |
| H | 180 | 70 |
| m | 160 | 40 |

La resta reproduce un ejemplo didáctico de programación y carece de valor clínico.

## Compilar y ejecutar

Desde la raíz del proyecto con JDK 17, ejecuta el comando de compilación y elige la clase que quieras probar.

```sh
javac -encoding UTF-8 -d build src/ejercicio17/JuegoAleatorio.java src/ejercicio17/PesoIdeal.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio17.JuegoAleatorio
java "-Dfile.encoding=UTF-8" -cp build ejercicio17.PesoIdeal
```

Las clases que usan `JOptionPane` necesitan un escritorio gráfico.
