# Ejercicio 12. Entrada de datos con Scanner y JOptionPane

[Vídeo 15 de Píldoras Informáticas](https://www.youtube.com/watch?v=Okr4kMCcBAc)

[EntradaDatos.java](../src/ejercicio12/EntradaDatos.java) · [EntradaDatos2.java](../src/ejercicio12/EntradaDatos2.java)

## Primero la edad, después el nombre

En `EntradaDatos` (1:30–9:00), escribe `19`, pulsa Intro y escribe `Juan`. La salida termina con estas dos líneas.

```text
Hola Juan
Tienes 19 años
```

Para reproducir el fallo, comenta la primera llamada a `entrada.nextLine()`. La segunda leerá el resto vacío de la línea del número. Si en su lugar usas `next()`, el programa esperará una palabra antes de pedir el nombre. Con `nextLine()` en el lugar correcto también se conservan los espacios de `Ana María`.

## Tres ventanas y una suma

En `EntradaDatos2` (12:40–27:50), introduce `Juan`, `19` y `3525.17` en ese orden. El resultado aparece en consola.

```text
Te llamas Juan y el año que viene tendrás 20 años. Y tienes un salario de: 3525.17
```

Cada diálogo devuelve texto. Al concatenar `"19" + 1` se obtiene `"191"`. Tras la conversión, los paréntesis de `(edad + 1)` hacen que la suma ocurra antes de unir el resultado al saludo. Usa el punto decimal para `Double.parseDouble`.

## Compilar y ejecutar

Desde la raíz del proyecto con JDK 17, ejecuta el comando de compilación y elige la clase que quieras probar.

```sh
javac -encoding UTF-8 -d build src/ejercicio12/EntradaDatos.java src/ejercicio12/EntradaDatos2.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio12.EntradaDatos
java "-Dfile.encoding=UTF-8" -cp build ejercicio12.EntradaDatos2
```

Las clases que usan `JOptionPane` necesitan un escritorio gráfico.
