# Ejercicio 4: operadores en Java

**Vídeo del curso:** 7, Operadores en Java. [Ver lección](https://www.youtube.com/watch?v=0SG9exLJub8).

**Código:** [Operadores.java](../src/ejercicio04/Operadores.java).

## Prácticas del vídeo

El programa conserva en bloques separados los ejemplos que el profesor va modificando durante la lección:

1. Inicializar una edad con 0 y una cadena con `""`, como se explica entre los minutos 4 y 8. Cambiar después sus valores es válido; un cálculo anterior no se actualiza automáticamente.
2. Partir de una edad de 15 y probar `++`, `--` y `+= 10`. La forma `edad = edad + 10` vuelve a sumar diez si también se ejecuta, por lo que el resultado acumulado es 35. Se practica entre los minutos 14 y 16.
3. Calcular `6 % 3` y `7.0 % 3.0` para comprobar el resto de una división, según los ejemplos de los minutos 9 y 16.
4. Dividir 5 entre 2 con operandos `int` y guardar el resultado en un `double`: aparece 2.0. Repetir con un divisor `double`: aparece 2.5. Se muestra entre los minutos 18 y 22.
5. Concatenar un texto, la edad 19 y el texto `años`, como se muestra entre los minutos 23 y 25.

Los operadores relacionales y lógicos se presentan en este vídeo; su uso con las estructuras de control se desarrollará en las lecciones de condicionales. Los operadores de bits y el ternario también se anuncian para más adelante.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio04/Operadores.java
java -Dfile.encoding=UTF-8 -cp build ejercicio04.Operadores
```

La opción de codificación hace que la salida, incluida la palabra `años`, se escriba en UTF-8.

Resultado esperado:

```text
Media calculada con edad inicial 0: 0.0
15 con incremento de uno: 16
15 con decremento de uno: 14
15 con aumento de diez: 25
Tras sumar otros diez: 35
Resto de 6 entre 3: 0
Resto de 7.0 entre 3.0: 1.0
5 entre 2, operandos int: 2.0
5 entre 2.0, operando double: 2.5
Juan tiene 19 años
```

## Qué explica los resultados

La división utiliza los tipos de sus operandos. Asignar su resultado a `double` no recupera una fracción que ya se perdió en la división entera. Para estos valores, utilizar un operando `double` permite obtener 2.5.

Los paréntesis de las impresiones con `%` hacen que se calcule el resto antes de concatenarlo con el texto. En la última impresión, `+` une texto y número en una cadena.

Para distinguir la sintaxis: `=` asigna un valor, `==` compara valores primitivos, `!=` significa distinto, `&&` es la conjunción lógica y `||` la disyunción lógica. Para comparar el contenido de cadenas se utilizará `equals`; `==` entre objetos compara referencias.

## Para repasar a mano

Predecir la salida antes de ejecutar. Sustituir `edad += 10` por `edad -= 10` y volver a calcular los valores siguientes. Cambiar los valores de las divisiones y comprobar la diferencia entre cociente y resto. Restaurar los ejemplos antes de comparar con la salida documentada.
