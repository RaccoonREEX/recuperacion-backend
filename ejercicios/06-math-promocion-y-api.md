# Ejercicio 6: promoción de tipos, Math y API

**Vídeo del curso:** 9, Clase Math y API. [Ver lección](https://www.youtube.com/watch?v=BwZexhLgcfA).

**Código:** [CalculosConMath.java](../src/ejercicio06/CalculosConMath.java).

## Prácticas de la lección

Antes de introducir `Math`, el vídeo desarrolla ejemplos de asignación y promoción de tipos que también se conservan en el programa:

1. Declarar tres enteros e inicializarlos mediante `a = b = c = 4`, como se explica al principio del vídeo.
2. Sumar dos variables `byte` con valores 15 y 25. La expresión da un `int`, por lo que no puede asignarse directamente a otro `byte`.
3. Convertir expresamente la suma mediante `(byte) (numeroUno + numeroDos)` y comprobar que el resultado es 40, como se practica hacia el minuto 12.
4. Comparar las clases envolventes de los operandos y de su suma con la expresión de inspección que se muestra entre los minutos 13 y 14.
5. Leer la documentación de `Math.sqrt` y comprobar el ejemplo de la raíz de 9.0 que se explica hacia el minuto 30.

La segunda parte del vídeo se centra en consultar la API. El programa ejecuta ese ejemplo de raíz para comprobar la lectura de la documentación; las siguientes lecciones amplían el uso práctico de `Math`.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio06/CalculosConMath.java
java -cp build ejercicio06.CalculosConMath
```

Resultado esperado:

```text
Asignacion encadenada: a=4, b=4, c=4
Suma guardada en int: 40
Suma convertida a byte: 40
Envolvente de numeroUno: Byte
Envolvente de numeroDos: Byte
Envolvente de la suma: Integer
Raiz cuadrada de 9.0: 3.0
Raiz cuadrada con argumento int: 3.0
```

## Consultar la API

En la [documentación oficial de Math para Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Math.html#sqrt(double)) se identifica el paquete `java.lang`, se busca `sqrt` en la lista de métodos y se lee su declaración:

```java
public static double sqrt(double a)
```

`public` permite acceder al método; `static` permite llamarlo mediante `Math.sqrt`; el primer `double` indica el resultado y el segundo el tipo del parámetro. Por eso se guarda el resultado en un `double`. El nombre `Math` pertenece a `java.lang` y puede utilizarse aquí sin añadir un `import`.

## Qué se está comprobando con los tipos

La suma de las dos variables `byte` produce un `int`. El casting explícito permite convertir ese resultado; para el 40 de esta práctica no se pierde información. El rango de `byte` es de -128 a 127: convertir un valor fuera de ese rango puede cambiar el número y no equivale a validarlo.

La expresión `((Object) valor).getClass().getSimpleName()` convierte el primitivo en un objeto envolvente mediante autoboxing antes de consultar su clase. Por eso la consola muestra `Byte` e `Integer`; no significa que las variables primitivas hayan cambiado a objetos en sus declaraciones originales.

## Para repasar a mano

Predecir el valor de las tres variables de la asignación encadenada. Comentar el casting de la suma y leer el error del compilador. Buscar `sqrt` en la API, identificar el parámetro y el retorno, y comprobar el ejemplo con 9 y con 9.0.
