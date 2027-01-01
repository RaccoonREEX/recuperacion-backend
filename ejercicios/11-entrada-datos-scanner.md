# Ejercicio 11: entrada de datos con Scanner

**Lección del curso:** 14, Entrada/Salida de datos. [Ver vídeo enlazado por la plataforma](https://www.youtube.com/watch?v=GFRkQm6JzJQ).

**Código:** [EntradaDatos.java](../src/ejercicio11/EntradaDatos.java).

La ficha del curso indica 25 minutos; su reproductor enlaza actualmente a «Leer datos por consola en Java | Clase Scanner desde cero», de unos 40 minutos. La práctica sigue ese vídeo.

## Práctica del vídeo

Crear la clase `EntradaDatos` y un objeto `Scanner` asociado a `System.in` (minutos 20–27). Pedir el nombre, leerlo con `nextLine()` y mostrar un saludo (minutos 27–33). Ampliar el programa para pedir la edad con `nextInt()`, mostrarla concatenada con `años` y cerrar el escáner con `close()` al terminar (minutos 33–38).

Se mantiene la versión ampliada en una sola clase. Los mensajes separados permiten identificar en qué lectura está esperando el programa, tal como propone el profesor al explicar el flujo de ejecución.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio11/EntradaDatos.java
java -Dfile.encoding=UTF-8 -cp build ejercicio11.EntradaDatos
```

Escribir el nombre cuando aparezca la primera pregunta y pulsar Enter. Escribir la edad cuando aparezca la segunda y pulsar Enter otra vez.

Datos de ejemplo, en ese orden:

```text
Juan
19
```

Salida del programa para esos datos, sin incluir el eco de lo tecleado:

```text
Introduce tu nombre, por favor:
Introduce tu edad, por favor:
Hola Juan
Tienes 19 años
```

También se puede probar con un nombre que contenga espacios, como `Ana María`: `nextLine()` conserva la línea completa.

## Qué hace cada elemento

| Elemento | Función en la práctica |
| --- | --- |
| `import java.util.Scanner` | Permite usar el nombre simple `Scanner` |
| `new Scanner(System.in)` | Construye un escáner sobre la entrada estándar |
| `entrada.nextLine()` | Devuelve el nombre como `String` |
| `entrada.nextInt()` | Lee la edad como `int` |
| `System.out.println(...)` | Envía mensajes a la salida estándar y añade salto de línea |
| `entrada.close()` | Cierra el escáner y su fuente de entrada |

La [API de Scanner de Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Scanner.html) permite consultar sus constructores y métodos. Las lecturas se realizan sobre la instancia `entrada`; `nextLine()` y `nextInt()` no son métodos estáticos.

En esta práctica se supone que se introduce un entero válido. Si se escribe texto para la edad, `nextInt()` lanza `InputMismatchException`; el manejo de errores queda para lecciones posteriores. Tampoco se comprueba todavía si la edad tiene sentido como dato personal.

Cerrar este escáner también cierra `System.in`. Por eso se cierra una sola vez, al acabar este programa, y no se intenta abrir otro para continuar leyendo del mismo flujo.

## Para repasar a mano

Reescribir el programa identificando las dos instrucciones donde espera datos. Probar con `Juan` y `19`, y después con `Ana María` y `22`. Explicar por qué el nombre se guarda en `String` y la edad en `int`.

Observar que declarar `Scanner entrada;` no basta para leer: el constructor crea el objeto y lo conecta con la fuente de entrada. Comparar esa declaración con la del ejercicio anterior.
