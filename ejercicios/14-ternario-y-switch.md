# Ejercicio 14. Operador ternario y dos formas de usar switch

[Vídeo 17 de Píldoras Informáticas](https://www.youtube.com/watch?v=h7fR7130xeI)

[OperatorTernario.java](../src/ejercicio14/OperatorTernario.java) · [UsoSwitch.java](../src/ejercicio14/UsoSwitch.java) · [UsoSwitch2.java](../src/ejercicio14/UsoSwitch2.java) · [UsoSwitchMesTexto.java](../src/ejercicio14/UsoSwitchMesTexto.java)

## Prácticas

| Clase | Entrada | Resultado |
| --- | --- | --- |
| `OperatorTernario` (19:10) | 17 y después 18 en otra ejecución | Menor y mayor de edad, respectivamente |
| `UsoSwitch` (26:20) | 1, 7 o 13 | Enero, Julio o Número de mes incorrecto |
| `UsoSwitch2` (34:50) | Lunes o Sábado | Laborable o Festivo |
| `UsoSwitchMesTexto` (reto de 32:45) | Febrero | 2 |

En el `switch` clásico, cada `break` impide que la ejecución continúe en el mes siguiente. En el moderno, cada rama produce un valor que se asigna a `resultado`. El bloque `default` imprime `Procesando...` y entrega `Día no válido` con `yield`.

Prueba `Miércoles` y después `miércoles`. La segunda entrada llega a `default` porque las cadenas se comparan respetando mayúsculas y tildes.

## Compilar y ejecutar

Desde la raíz del proyecto con JDK 17, ejecuta el comando de compilación y elige la clase que quieras probar.

```sh
javac -encoding UTF-8 -d build src/ejercicio14/OperatorTernario.java src/ejercicio14/UsoSwitch.java src/ejercicio14/UsoSwitch2.java src/ejercicio14/UsoSwitchMesTexto.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio14.OperatorTernario
java "-Dfile.encoding=UTF-8" -cp build ejercicio14.UsoSwitch
java "-Dfile.encoding=UTF-8" -cp build ejercicio14.UsoSwitch2
java "-Dfile.encoding=UTF-8" -cp build ejercicio14.UsoSwitchMesTexto
```
