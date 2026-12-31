# Ejercicio 5: declaración múltiple y constantes

**Vídeo del curso:** 8, Declaración múltiple y constantes. [Ver lección](https://www.youtube.com/watch?v=5vWUjGbUslE).

El vídeo desarrolla dos prácticas. Se conservan en dos clases del paquete `ejercicio05`, dentro del mismo ejercicio.

## 1. Declaración múltiple

**Código:** [DeclaracionMultiple.java](../src/ejercicio05/DeclaracionMultiple.java).

Entre los minutos 6 y 12 se declaran tres variables `int` en una instrucción, se asignan los valores 7 y 9 y se suman. Después se repite la operación declarando e inicializando las variables juntas. También se analiza `int a, b = 10;`: ambas variables son enteras, pero solo `b` queda inicializada.

El programa añade impresiones para comprobar ambas sumas y el cambio de `b` de 10 a 15 que se muestra al introducir las constantes.

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio05/DeclaracionMultiple.java src/ejercicio05/UsoConstantes.java
java -cp build ejercicio05.DeclaracionMultiple
```

Resultado esperado:

```text
Suma con inicializacion separada: 16
Suma con inicializacion conjunta: 16
b al declarar: 10
a despues de inicializar: 10
b despues de cambiar: 15
```

## 2. Uso de constantes

**Código:** [UsoConstantes.java](../src/ejercicio05/UsoConstantes.java).

Desde el minuto 12 se crea una clase para practicar `final`: una constante local recibe el valor 9 y el compilador rechaza que se le asigne otro. Entre los minutos 22 y 24 se convierte una cantidad de 7 pulgadas a centímetros utilizando el factor fijo 2.54. Se incluye también la conversión inversa que explica el profesor y la constante de clase `PI` que presenta al final.

Después de compilar con el comando anterior:

```sh
java -cp build ejercicio05.UsoConstantes
```

Resultado esperado:

```text
Constante local: 9
7 pulgadas equivalen a 17.78 cm
Conversion inversa: 7.0 pulgadas
Aproximacion de pi: 3.1416
```

Las constantes tienen nombres que describen su propósito. El factor `CENTIMETROS_POR_PULGADA` permite leer directamente las dos fórmulas:

```text
centimetros = pulgadas * factor
pulgadas = centimetros / factor
```

`PI` contiene la aproximación 3.1416 utilizada en la lección. Los detalles de los miembros de clase y de `static` se ampliarán más adelante; aquí se conserva la declaración que se introduce en este vídeo.

## Para repasar a mano

Probar temporalmente la impresión de `a` antes de asignarle un valor y leer el error del compilador. Hacer lo mismo con la reasignación de `ejemplo`, que está comentada. Volver a comentar ambas pruebas para que el proyecto compile. Cambiar las pulgadas y calcular a mano cuántos centímetros deben resultar.
