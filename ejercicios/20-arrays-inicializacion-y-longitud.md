# Ejercicio 20. Crear, inicializar y recorrer arrays

[Vídeo 23 de Píldoras Informáticas: Arrays en Java](https://www.youtube.com/watch?v=BQ1P0mUZnPI), duración 33:32.

[UsoArrays.java](../src/ejercicio20/UsoArrays.java) · [InicializacionAbreviada.java](../src/ejercicio20/InicializacionAbreviada.java)

## Asignar valores y leerlos por su índice

Entre 11:05 y 21:25 se crea un `int[5]`, se asignan los valores 5, 15, 51, 53 y 95, y se accede a sus posiciones. `UsoArrays` conserva esa declaración explícita y muestra primero el cuarto elemento, cuyo índice es 3. Después resuelve la práctica propuesta hacia 16:35: sustituir cinco impresiones por un bucle `for`.

Salida de `UsoArrays`:

```text
Cuarto elemento: 53
Valor del índice 0 = 5
Valor del índice 1 = 15
Valor del índice 2 = 51
Valor del índice 3 = 53
Valor del índice 4 = 95
```

Un array de enteros recién creado contiene ceros. Las asignaciones cambian esos valores iniciales. Tener cinco elementos permite acceder a los índices 0 a 4; acceder al índice 5 provoca `ArrayIndexOutOfBoundsException`.

## Inicializar con llaves y usar length

Desde 21:30 se reemplazan las asignaciones individuales por un inicializador entre llaves. A partir de 23:50 se añaden valores para demostrar por qué un límite fijo de cinco deja elementos sin recorrer. Hacia 25:55 se introduce `miArray.length` y, hacia 28:05, se añaden 105, 1, 2, 7 y 7005.

`InicializacionAbreviada` utiliza los cinco valores iniciales y esos cinco valores finales. Se reduce así la lista de prueba intermedia del vídeo para poder comparar las dos declaraciones con facilidad. El bucle recorre diez elementos y termina en el índice 9:

```text
Longitud: 10
Valor del índice 0 = 5
Valor del índice 1 = 15
Valor del índice 2 = 51
Valor del índice 3 = 53
Valor del índice 4 = 95
Valor del índice 5 = 105
Valor del índice 6 = 1
Valor del índice 7 = 2
Valor del índice 8 = 7
Valor del índice 9 = 7005
```

Para repasarlo a mano, deja solo los cinco valores iniciales en esta segunda clase: imprimirá longitud 5 y recorrerá los mismos valores que la primera. Después vuelve a añadir los cinco restantes. Cambia el inicializador, sin cambiar la condición del bucle. Cada array tiene un tamaño fijo durante su existencia; editar el inicializador y ejecutar otra vez crea un array nuevo.

## Apuntes que anticipa el vídeo

El cierre, desde 29:00, presenta `List.of` y los records como adelanto de temas posteriores. No plantea otra práctica para entregar. Una lista creada con `List.of`, disponible desde Java 9, impide añadir, borrar o reemplazar elementos; sus objetos internos pueden seguir siendo mutables. Véase la [guía de colecciones no modificables de Oracle](https://docs.oracle.com/en/java/javase/17/core/creating-immutable-lists-sets-and-maps.html).

Un record permite agrupar datos, por ejemplo un nombre y un array de notas. Sus campos son finales, pero eso no vuelve inmutable el contenido de un array que almacene. La [documentación de records de Java 17](https://docs.oracle.com/en/java/javase/17/language/records.html) amplía este anticipo.

## Compilar y ejecutar

Desde la raíz del repositorio con JDK 17:

```sh
javac -encoding UTF-8 -d build src/ejercicio20/UsoArrays.java src/ejercicio20/InicializacionAbreviada.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio20.UsoArrays
java "-Dfile.encoding=UTF-8" -cp build ejercicio20.InicializacionAbreviada
```
