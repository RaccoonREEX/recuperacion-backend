# Ejercicio 9: manipulación de cadenas

**Lección del curso:** 12, Manipulación de cadenas. Clase String II. [Ver vídeo enlazado por la plataforma](https://www.youtube.com/watch?v=oJpcnvYEWbc).

**Código:** [ManipulacionCadenas.java](../src/ejercicio09/ManipulacionCadenas.java).

La ficha del curso indica String II y 19 minutos, pero su reproductor enlaza actualmente al vídeo «String en Java desde cero | Métodos y manipulación de cadenas», de unos 39 minutos. Esta práctica sigue el contenido de ese vídeo, que incluye tanto longitud e índices como extracción y comparación de cadenas.

## Prácticas del vídeo

1. Guardar `Juan` en una variable `String`. Obtener su longitud en una variable y directamente en consola, y concatenarla en un mensaje (minutos 14–20).
2. Usar `charAt` para obtener letras mediante índices que comienzan en cero (minutos 20–23).
3. Resolver la propuesta del minuto 23: obtener la última letra de un nombre sin escribir un índice fijo. Se usa `nombre.charAt(nombre.length() - 1)` y se comprueba con `Francisco` y `Ana`, como en la lección. Se conserva también el índice fijo 3 para mostrar por qué deja de servir.
4. Extraer `es` de la frase del vídeo con `substring(4, 6)`, mostrar el límite excluido con `substring(4, 5)`, concatenar la subcadena y utilizar la sobrecarga de un solo argumento (minutos 26–33).
5. Comparar `David` con variantes de mayúsculas y minúsculas mediante `equals` y `equalsIgnoreCase` (minutos 34–38).

Se conservan juntas las variantes que el profesor va sustituyendo en su programa para poder comparar sus resultados.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio09/ManipulacionCadenas.java
java -Dfile.encoding=UTF-8 -cp build ejercicio09.ManipulacionCadenas
```

Resultado esperado:

```text
Longitud guardada: 4
Longitud directa: 4
Mi nombre tiene 4 letras
Primera letra de Juan: J
Letra en el indice 2: a
Ultima letra de Juan: n
Francisco con indice fijo 3: n
Ultima letra de Francisco: o
Ultima letra de Ana: a
substring(4, 5): e
substring(4, 6): es
Hoy es viernes
substring(4): es un estupendo día para aprender a programar en Java
David y David con equals: true
David y david con equals: false
David y david ignorando mayusculas: true
David y dAvId ignorando mayusculas: true
```

## Qué conviene recordar

Según la [API de String de Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/String.html), estos métodos se aplican a una instancia:

| Método | Resultado | Regla para estos ejemplos |
| --- | --- | --- |
| `length()` | `int` | Longitud del texto |
| `charAt(indice)` | `char` | Índice desde 0 hasta `length() - 1` |
| `substring(inicio, fin)` | `String` | Incluye inicio y excluye fin |
| `substring(inicio)` | `String` | Extrae desde inicio hasta el final |
| `equals(otro)` | `boolean` | Compara contenido y distingue mayúsculas |
| `equalsIgnoreCase(otro)` | `boolean` | Compara contenido sin distinguir mayúsculas |

El segundo argumento de `substring` es un índice final, no el número de caracteres que se extraen. `==` compara referencias de objetos; para comparar el texto se utilizan los métodos de la tabla.

La solución de la última letra presupone una cadena no vacía. Además, Java cuenta unidades UTF-16: algunos símbolos, como ciertos emojis, ocupan dos posiciones. Los nombres usados aquí no presentan ese caso.

## Para repasar a mano

Rehacer primero la propuesta de la última letra sin mirar la solución. Probar con un nombre de una sola letra y explicar por qué funciona el índice 0. Dibujar los índices de `Hoy es` y predecir los resultados de las dos llamadas a `substring` antes de ejecutar.

El vídeo también propone imaginar aplicaciones de estos métodos: `length()` permite comprobar una longitud mínima en un formulario, `substring` sirve para extraer una sección de un texto cuyos límites conocemos y `equalsIgnoreCase` permite comparar nombres escritos con distinta capitalización. Son ideas de aplicación; esta lección todavía no desarrolla un formulario.
