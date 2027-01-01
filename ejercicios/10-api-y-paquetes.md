# Ejercicio 10: API, paquetes e inmutabilidad

**Lección del curso:** 13, Acercamiento a la API. Paquetes. [Ver vídeo enlazado por la plataforma](https://www.youtube.com/watch?v=kv0dR_-u_78).

**Código:** [InmutabilidadString.java](../src/ejercicio10/InmutabilidadString.java) y [UsoImportaciones.java](../src/ejercicio10/UsoImportaciones.java).

La ficha indica 24 minutos; el vídeo que enlaza actualmente su reproductor dura unos 42 minutos. Esta lección no plantea un ejercicio independiente con enunciado cerrado. Se reúnen sus ejemplos de código y la consulta de la API.

## Prácticas del vídeo

1. Crear `String saludo = "Hola"`, concatenar `Mundo cruel` y después `Hasta luego`, reasignando la variable (minutos 3–14). Se añade la referencia `original` únicamente para poder observar que el primer texto sigue siendo `Hola`.
2. Declarar una variable de tipo `Scanner`. Comprobar que su nombre simple necesita importación porque pertenece a `java.util`, mientras `String` y `System` se utilizan sin import explícito (minutos 21–25).
3. Comparar `import java.util.Scanner;` con `import java.util.*;`. Declarar también una variable de tipo `Timer`, como en el vídeo (minutos 25–27). Se mantiene la variante con asterisco para estudiar ambas declaraciones en el mismo programa.
4. Consultar la organización módulo, paquete y clase en la API (minutos 36–41). El vídeo presenta los módulos de forma teórica y deja su creación para más adelante.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio10/InmutabilidadString.java src/ejercicio10/UsoImportaciones.java
java -cp build ejercicio10.InmutabilidadString
```

Resultado esperado de `InmutabilidadString`:

```text
Hola
Hola Mundo cruel
Hola Mundo cruel Hasta luego
Referencia original: Hola
```

Ejecutar después la práctica de importaciones:

```sh
java -cp build ejercicio10.UsoImportaciones
```

Resultado esperado:

```text
Hola
```

`Scanner entrada;` y `Timer z;` son declaraciones locales, sin inicializador. La práctica comprueba que el compilador reconoce ambos tipos. Todavía no se crean objetos de esas clases ni se leen sus variables; por eso el programa no solicita datos.

## Consulta de la API

| Clase | Paquete | Módulo | Referencia |
| --- | --- | --- | --- |
| `String` | `java.lang` | `java.base` | [API de String](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/String.html) |
| `Scanner` | `java.util` | `java.base` | [API de Scanner](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Scanner.html) |
| `Timer` | `java.util` | `java.base` | [API de Timer](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Timer.html) |

Los paquetes organizan los nombres de las clases. Un módulo agrupa paquetes y declara dependencias y exportaciones. La [especificación de Java, capítulo 7](https://docs.oracle.com/javase/specs/jls/se17/html/jls-7.html), explica que `java.lang` se importa implícitamente. También permite utilizar un nombre cualificado como `java.util.Scanner` sin importarlo.

El asterisco permite resolver nombres de tipos del paquete indicado; no incluye sus subpaquetes ni carga todas sus clases en memoria. Los imports ayudan al compilador a resolver nombres. En esta práctica se conserva el asterisco para comparar la sintaxis del vídeo; otra solución es importar `Scanner` y `Timer` por separado.

Un `String` es inmutable: cambiar la referencia de `saludo` no modifica el objeto al que sigue apuntando `original`. La recolección de basura gestiona objetos que dejan de ser alcanzables; esta práctica no necesita forzarla ni comprobar cuándo ocurre.

## Para repasar a mano

Sustituir temporalmente el asterisco por `Scanner` y compilar: `Timer` dejará de resolverse. Añadir `import java.util.Timer;` y volver a compilar. Después comentar ambos imports y observar los errores de los dos tipos, mientras `String` y `System` siguen disponibles. Restaurar finalmente una variante que compile.

En Eclipse, probar la corrección rápida **Import Scanner (java.util)** sobre el nombre que aparece como error. Consultar después la API y localizar el paquete y módulo que figuran en la tabla. Dibujar dos flechas, desde `original` y desde `saludo`, para explicar el resultado de la concatenación.
