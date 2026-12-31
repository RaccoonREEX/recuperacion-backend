# Ejercicio 2: tipos de datos, variables e inferencia

**Vídeo del curso:** 5, Estructuras principales II. Inferencia de tipos. [Ver lección](https://www.youtube.com/watch?v=ZJEHc8oQw_0).

**Código:** [TiposYVariables.java](../src/ejercicio02/TiposYVariables.java).

## Práctica de la lección

Este vídeo explica la teoría y presenta ejemplos de declaraciones; al final anuncia que en el siguiente vídeo los llevará a Eclipse. No propone un ejercicio con un enunciado independiente. Aquí se reúnen sus ejemplos en un programa ejecutable para comprobarlos en consola.

1. Representar el número 35 con `byte`, `short`, `int` y `long`.
2. Declarar valores `float`, `double`, `char` y `boolean` para completar los ocho tipos primitivos.
3. Declarar `salario`, inicializarlo en 3500 y calcular el resultado de sumarle 500, como se explica entre los minutos 15 y 20.
4. Escribir las declaraciones con `var` que aparecen entre los minutos 28 y 32: un entero, un decimal, un texto y una letra.
5. Cambiar el valor de una variable inferida y observar que su tipo sigue siendo el mismo.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio02/TiposYVariables.java
java -cp build ejercicio02.TiposYVariables
```

Resultado esperado:

```text
byte: 35
short: 35
int: 35
long: 35
float: 3.1415927
double: 5.5
char: b
boolean: true
Salario inicial: 3500
Salario con aumento: 4000
Numero inferido (int): 10
Decimal inferido (double): 5.5
Texto inferido (String): Hola
Letra inferida (char): w
Edad tras cambiar su valor: 36
```

## Ideas que conviene distinguir

- `int salario;` declara una variable local. `salario = 3500;` la inicializa. No puede leerse antes de recibir un valor.
- `var` se utiliza en declaraciones de variables locales con inicializador. El compilador determina el tipo en la compilación; la variable no se convierte en una variable de tipo dinámico.
- `var numero = 10;` infiere `int`, mientras que `var decimalInferido = 5.5;` infiere `double` por el tipo del literal.
- `String` representa texto y es una clase. `char` es un tipo primitivo que representa una unidad de código UTF-16.
- `float` y `double` tienen precisión finita. Los números de este ejercicio sirven para practicar tipos; no constituyen un modelo de cálculo monetario exacto.

## Para repasar a mano

Antes de ejecutar, predecir qué mostrará cada línea. Cambiar `condicion` a `false` y comprobarlo. Descomentar temporalmente la asignación de `5.5` a `edadInferida` para leer el error del compilador y volver a dejarla comentada después.
