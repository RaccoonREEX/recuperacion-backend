# Ejercicio 7: casting y clase Math

**Vídeo del curso:** 10, Clase Math, Casting y API. [Ver lección](https://www.youtube.com/watch?v=hkyyaEq84Qg).

**Código:** [UsoMath.java](../src/ejercicio07/UsoMath.java).

## Prácticas del vídeo

1. Crear la clase `UsoMath` y consultar el método `sqrt` en la API, como se hace desde el minuto 9.
2. Calcular la raíz de 9. La asignación directa a un `int` no compila porque `sqrt` devuelve `double`. Comparar las dos soluciones que se muestran: conservar el resultado en `double` o aplicar `(int)`.
3. Repetir con la raíz de 10 para comprobar la pérdida de la fracción al convertir el resultado a entero, como se practica hacia el minuto 24.
4. Convertir el decimal 9.5698 a entero, ejemplo utilizado para explicar el truncamiento.
5. Calcular 5 al cubo con `Math.pow(5, 3)`, ejemplo de dos argumentos que se presenta hacia el minuto 28. Se imprime también su conversión a entero para comparar los tipos.

Se conservan las variantes en variables separadas para que todos los resultados puedan compararse en una ejecución.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio07/UsoMath.java
java -cp build ejercicio07.UsoMath
```

Resultado esperado:

```text
Raiz de 9 conservada como double: 3.0
Raiz de 9 convertida a int: 3
Raiz de 10 conservada como double: 3.1622776601683795
Raiz de 10 convertida a int: 3
9.5698 convertida a int: 9
5 elevado al cubo como double: 125.0
Potencia convertida a int: 125
```

## Parámetros, resultado y conversión

La [API oficial de Math](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Math.html) permite distinguir los parámetros que recibe cada método y el tipo que devuelve:

| Método | Parámetros | Resultado |
| --- | --- | --- |
| `Math.sqrt` | Un `double` | Un `double` con la raíz cuadrada |
| `Math.pow` | Dos `double`: base y exponente | Un `double` con la potencia |

En estos ejemplos Java convierte implícitamente los argumentos `int` a `double`. Para asignar después el resultado `double` a un `int`, el programa utiliza una conversión explícita, escrita como `(int)` delante de la expresión.

Convertir 3.0 en 3 conserva su valor. Convertir 3.1622776601683795 en 3 descarta la fracción. El casting de estos valores a `int` trunca hacia cero; no aplica un redondeo al entero más cercano. Debe decidirse si esa pérdida de información es adecuada para el cálculo.

## Para repasar a mano

Descomentar temporalmente la asignación incorrecta para leer el error del compilador y volver a comentarla. Cambiar el argumento de `sqrt` y predecir si el casting conservará el valor exacto. Intercambiar la base y el exponente de `pow` y comprobar que el cálculo también cambia.
