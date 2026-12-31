# Ejercicio 3: uso de variables y comentarios

**Vídeo del curso:** 6, Estructuras principales III. [Ver lección](https://www.youtube.com/watch?v=DY1GbOM7rqs).

**Código:** [UsoVariables.java](../src/ejercicio03/UsoVariables.java).

## Prácticas del vídeo

La lección lleva a código los conceptos del vídeo anterior mediante una clase llamada `UsoVariables`. Aquí se conservan sus distintas pruebas en bloques separados para poder compararlas sin sobrescribir los ejemplos anteriores.

1. Declarar `byte edad;`, inicializarla en 17 e imprimirla. Repetir la declaración y la inicialización en una sola instrucción, como se muestra entre los minutos 10 y 14.
2. Declarar la edad con `var` y su inicializador en la misma instrucción. La variante `var edad;` no compila, como se explica entre los minutos 15 y 17.
3. Cambiar el valor de 17 a 35 antes de imprimirlo y comprobar que aparece 35.
4. Imprimir primero el 17 y cambiar la variable después. La consola conserva lo que ya se imprimió, aunque la variable termine valiendo 35. El programa añade una segunda impresión para comprobar ese valor final.
5. Insertar comentarios de una línea y de varias líneas, como se practica desde el minuto 20.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio03/UsoVariables.java
java -cp build ejercicio03.UsoVariables
```

Resultado esperado:

```text
Edad declarada antes de inicializar: 17
Edad inicializada al declarar: 17
Edad inferida despues del cambio: 35
Valor impreso antes del cambio: 17
Valor almacenado al terminar: 35
```

## Comentarios y errores que se prueban

`//` inicia un comentario que termina al acabar la línea. `/*` abre un comentario de bloque y `*/` lo cierra. Estos comentarios explican el programa y no producen salida en consola.

Al final de la clase hay instrucciones incorrectas dejadas como comentarios. Se pueden probar por separado para observar que el compilador rechaza una declaración con `var` sin inicializador y la lectura de una variable local sin inicializar. Después deben volver a comentarse.

Java distingue mayúsculas y minúsculas: `edad` y `Edad` son nombres diferentes. La clase que se ejecuta utiliza el identificador `main` en minúsculas para su punto de entrada; `main` es un identificador, no una palabra reservada.

## Para repasar a mano

Mover la asignación de 35 antes o después de una impresión y predecir la salida. Sustituir la declaración explícita `byte` por `short` o `int`, como propone el profesor al final del vídeo, y comprobar que los valores 17 y 35 se admiten en esos tipos. Al probar `var`, mantener siempre el inicializador en la propia declaración.
