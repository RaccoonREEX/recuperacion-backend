# Ejercicio 13. Mayoría de edad y tramos con if y else if

[Vídeo 16 de Píldoras Informáticas](https://www.youtube.com/watch?v=d7Erga4LQ_w)

[CondicionalIF.java](../src/ejercicio13/CondicionalIF.java) · [CondicionalTramos.java](../src/ejercicio13/CondicionalTramos.java)

## Dos formas de clasificar la misma edad

- `CondicionalIF` (28:20–35:40) compara la edad con 18. Prueba 15 y 27 para recorrer las dos ramas.
- `CondicionalTramos` (35:40–43:00) se queda con el primer límite que cumple la edad. Con cuatro `if` independientes, 30 produciría tres mensajes. La cadena `else if` elige uno solo.

| Entrada | Mayoría de edad | Tramo |
| --- | --- | --- |
| 15 | Menor | Eres muy joven |
| 18 | Mayor | Eres muy joven |
| 30 | Mayor | Eres joven |
| 55 | Mayor | Eres maduro |
| 85 | Mayor | Cuídate |
| 125 | Mayor | Dónde vas con esa edad!!! |

A los 18 se cumplen tanto `edad >= 18` en la primera práctica como `edad <= 18` en la segunda. Son dos preguntas distintas. El ejemplo supone edades no negativas.

Para repasar la introducción del vídeo, prueba a sustituir `import javax.swing.*` en el ejercicio anterior por `import javax.swing.JOptionPane`. También se puede escribir `javax.swing.JOptionPane.showInputDialog(...)` o importar el método con `import static javax.swing.JOptionPane.showInputDialog`.

## Compilar y ejecutar

Desde la raíz del proyecto con JDK 17, ejecuta el comando de compilación y elige la clase que quieras probar.

```sh
javac -encoding UTF-8 -d build src/ejercicio13/CondicionalIF.java src/ejercicio13/CondicionalTramos.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio13.CondicionalIF
java "-Dfile.encoding=UTF-8" -cp build ejercicio13.CondicionalTramos
```
