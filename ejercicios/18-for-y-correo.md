# Ejercicio 18. Repeticiones y búsqueda de una arroba

[Vídeo 21 de Píldoras Informáticas](https://www.youtube.com/watch?v=r6QP3-8qwNU)

[UsoFor.java](../src/ejercicio18/UsoFor.java) · [UsoForEmail.java](../src/ejercicio18/UsoForEmail.java)

## Diez repeticiones

`UsoFor` (3:30–13:50) imprime diez líneas con `Juan`. Prueba cada cabecera comentada en lugar de la activa. El contador puede crecer o decrecer. En el último caso, el nombre largo tiene que coincidir en la inicialización, la condición y el decremento.

## ¿Hay alguna arroba?

`UsoForEmail` (14:20–30:40) recorre cada posición desde 0 hasta `mail.length() - 1`. Con un límite fijo de 16, un texto corto puede provocar un error de índice y uno largo puede dejar caracteres sin revisar.

| Entrada | Resultado |
| --- | --- |
| `juan@pildoras.es` | Mail correcto |
| `juanpildoras.es` | Mail incorrecto |
| `un_nombre_muy_largo@ejemplo.es` | Mail correcto |
| `juan@pildoras@informaticas.es` | Mail correcto |

El último caso muestra el límite del indicador booleano. El reto del minuto 31 es contar las arrobas para rechazar la segunda. Se desarrolla en el ejercicio 19.

## Compilar y ejecutar

Desde la raíz del proyecto con JDK 17, ejecuta el comando de compilación y elige la clase que quieras probar.

```sh
javac -encoding UTF-8 -d build src/ejercicio18/UsoFor.java src/ejercicio18/UsoForEmail.java
java "-Dfile.encoding=UTF-8" -cp build ejercicio18.UsoFor
java "-Dfile.encoding=UTF-8" -cp build ejercicio18.UsoForEmail
```

Las clases que usan `JOptionPane` necesitan un escritorio gráfico.
