# Ejercicio 19. Contar arrobas y calcular factoriales

[Vídeo 22 de Píldoras Informáticas](https://www.youtube.com/watch?v=gPEIQNuvDFI)

[UsoFor.java](../src/ejercicio19/UsoFor.java) · [UsoFactorial.java](../src/ejercicio19/UsoFactorial.java) · [UsoFactorialGrande.java](../src/ejercicio19/UsoFactorialGrande.java)

## Comprobar dos condiciones

`UsoFor` (0:20–8:50) exige una sola arroba y al menos un punto. Prueba `juan@pildoras.es`, `juan@pildoras@.es`, `juan@pildoras` y `juan.pildoras`. Solo se acepta el primero. El ejercicio comprueba cantidades, sin validar la posición de los símbolos.

## Del contador al producto

`UsoFactorial` (10:10–22:00) multiplica en orden descendente. El 1 inicial permite obtener `0! = 1`. Con `int` el resultado se desborda a partir de 13. La versión con `long` admite hasta 20 y avisa cuando la entrada queda fuera del intervalo.

`UsoFactorialGrande` resuelve la ampliación del minuto 22. `BigInteger` conserva el resultado exacto de productos mayores.

| Número | Factorial |
| --- | --- |
| 4 | 24 |
| 6 | 720 |
| 15 | 1307674368000 |
| 20 | 2432902008176640000 |
| 21 | 51090942171709440000 |

Para observar el desbordamiento en una copia, cambia `long resultado = 1L` por `int resultado = 1`. El 15 da 2004310016, positivo pero incorrecto.

## Compilar y ejecutar

Desde la raíz del proyecto con JDK 17, ejecuta el comando de compilación y elige la clase que quieras probar.

```sh
javac -encoding UTF-8 -d build src/ejercicio19/UsoFor.java src/ejercicio19/UsoFactorial.java src/ejercicio19/UsoFactorialGrande.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio19.UsoFor
java "-Dfile.encoding=UTF-8" -cp build ejercicio19.UsoFactorial
java "-Dfile.encoding=UTF-8" -cp build ejercicio19.UsoFactorialGrande
```

Las clases que usan `JOptionPane` necesitan un escritorio gráfico.
