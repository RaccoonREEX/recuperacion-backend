# Ejercicio 8: Math, BigInteger y números aleatorios

**Vídeo del curso:** 11, Clases Math, BigInteger y métodos comunes en Math. [Ver lección](https://www.youtube.com/watch?v=uerM1mbU_FM).

La lección contiene varias prácticas. Se agrupan en dos clases para conservar los cálculos fijos y poder repetir la generación de números aleatorios.

## 1. Potencias y métodos comunes

**Código:** [MetodosMath.java](../src/ejercicio08/MetodosMath.java).

Se calcula 5 al cubo y se reproducen las pruebas con 25 elevado a 321 y a 560 que se muestran desde el minuto 4. Convertir esos resultados de `Math.pow` a `int` no obtiene el valor matemático exacto. Para 25 elevado a 321 se utiliza `BigInteger`, como se practica entre los minutos 6 y 12.

También se conservan el ejemplo de redondear 3.8, las dos sobrecargas de `round`, el valor absoluto de -45 y el mayor entre 3 y 7, presentados en la segunda mitad del vídeo.

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio08/MetodosMath.java src/ejercicio08/NumerosAleatorios.java
java -cp build ejercicio08.MetodosMath
```

Resultado esperado:

```text
5 al cubo como int: 125
Math.pow(25, 321) como double: Infinity
Conversion de 25^321 a int: 2147483647
Conversion de 25^560 a int: 2147483647
25 elevado a 321 con BigInteger: 54795233725210075993817327678528020815770218053100915581815115209765368782888368456853677291642613429397314856232981411673350225669153282558597851566480284514514422117595156991596956802311683345469887428655115863755067991341346311523630589391642119507689751341678813835689397527546311378720500368930588141727136894573178413947736588814024130860107905010828158834763566302796473298353236887596816330061474616987260422007466331706382334232330322265625
round con double 3.8: 4
round con float 3.8: 4
Valor absoluto de -45: 45
Mayor entre 3 y 7: 7
```

El resultado exacto de 25 elevado a 321 tiene 449 cifras. En cambio, `Math.pow(25, 321)` excede el rango de `double` y produce `Infinity`; su conversión a `int` produce el máximo de ese tipo, 2147483647.

En la [API oficial de BigInteger](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigInteger.html#pow(int)), `pow` recibe un exponente `int` y se llama sobre la base almacenada en el objeto. Por eso `base.pow(exponente)` tiene una forma distinta de `Math.pow(base, exponente)`. La importación `java.math.BigInteger` permite usar el nombre de esa clase.

## 2. Generación de números aleatorios

**Código:** [NumerosAleatorios.java](../src/ejercicio08/NumerosAleatorios.java).

Desde el minuto 15 se propone obtener números de 0 a 100 utilizando `Math.random`, una multiplicación y después casting o redondeo. El programa conserva una misma muestra para comparar las alternativas:

```sh
java -cp build ejercicio08.NumerosAleatorios
```

Los números generados pueden variar entre ejecuciones. Estas son las condiciones que deben cumplir sus seis líneas; los textos entre signos `< >` describen rangos y no se imprimen literalmente:

```text
Muestra entre 0 y 1: <double mayor o igual a 0 y menor que 1>
Muestra multiplicada por 100: <double mayor o igual a 0 y menor que 100>
Entero por truncamiento: <entero de 0 a 99>
Entero por round(double): <entero de 0 a 100>
Entero por round(float): <entero de 0 a 100>
Casting antes de multiplicar: 0
```

El 100 queda excluido al truncar `Math.random() * 100`. Al redondear puede aparecer 100; los extremos no tienen la misma probabilidad que los valores interiores. Las dos sobrecargas de `round` también pueden diferir cerca de ciertos límites por la precisión de `float` y `double`.

La [API oficial de Math](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Math.html) especifica el intervalo de `random` y los retornos de `round`: `long` cuando recibe `double`, e `int` cuando recibe `float`.

## Para repasar a mano

Comparar el resultado de `Math.pow` con el de `BigInteger`. Ejecutar varias veces la clase de aleatorios y explicar la diferencia entre truncar y redondear. Comprobar por qué `(int) muestra * 100` siempre produce 0, mientras que `(int) (muestra * 100)` permite obtener enteros de 0 a 99.
