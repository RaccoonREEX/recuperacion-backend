# Ejercicio 15. El efecto de break y el bucle while

[Vídeo 18 de Píldoras Informáticas](https://www.youtube.com/watch?v=OiUVhnuk25U)

[UsoSwitchSinBreak.java](../src/ejercicio15/UsoSwitchSinBreak.java) · [UsoSwitchBreak.java](../src/ejercicio15/UsoSwitchBreak.java) · [UsoWhile.java](../src/ejercicio15/UsoWhile.java)

## Comparar dos versiones del switch

Entre 5:10 y 10:45 se prueba el mismo día con y sin `break`. Cambia el valor fijo de `dia` y vuelve a compilar.

| Día | `UsoSwitchSinBreak` | `UsoSwitchBreak` |
| --- | --- | --- |
| 2 | Martes, Miércoles, Jueves, Viernes, Otro día | Martes |
| 4 | Jueves, Viernes, Otro día | Jueves |
| 6 o 7 | Otro día | Fin de semana |

En la última versión, el caso 6 no contiene instrucciones y comparte el bloque del 7.

## Repetir la petición de contraseña

En `UsoWhile` (24:20–36:10), prueba `abc`, `xyz` y `Lunes`. Verás dos veces `Contraseña incorrecta` y después `Acceso correcto`. La comparación con `equals` distingue mayúsculas. Cancelar cierra la práctica sin conceder acceso.

La clave fija sirve para observar cuándo se repite el bucle.

## Compilar y ejecutar

Desde la raíz del proyecto con JDK 17, ejecuta el comando de compilación y elige la clase que quieras probar.

```sh
javac -encoding UTF-8 -d build src/ejercicio15/UsoSwitchSinBreak.java src/ejercicio15/UsoSwitchBreak.java src/ejercicio15/UsoWhile.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio15.UsoSwitchSinBreak
java "-Dfile.encoding=UTF-8" -cp build ejercicio15.UsoSwitchBreak
java "-Dfile.encoding=UTF-8" -cp build ejercicio15.UsoWhile
```

Las clases que usan `JOptionPane` necesitan un escritorio gráfico.
