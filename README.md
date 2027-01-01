# Recuperación backend

Ejercicios de Java correspondientes al bloque **Fundamentos y estructuras básicas del lenguaje** del [curso de Píldoras Informáticas](https://www.pildorasinformaticas.es/app/#component=course&action=course&id=29634).

Cada ejercicio tiene su propio paquete, código comentado y una explicación para repasarlo y ejecutarlo por separado. La numeración de este repositorio empieza en 1 y corresponde a los vídeos 4 al 26 del curso.

## Requisitos y ejecución

Se utiliza el JDK 17 o posterior. No se necesitan bibliotecas externas.

Desde la carpeta principal del proyecto, para compilar y ejecutar el primer ejercicio:

```sh
javac -encoding UTF-8 -d build src/ejercicio01/PrimeraClase.java
java -cp build ejercicio01.PrimeraClase
```

En Eclipse se puede crear un proyecto Java, incorporar la carpeta `src` y ejecutar la clase de cada ejercicio mediante **Run As > Java Application**.

Los comandos de las lecciones que imprimen tildes incluyen `-Dfile.encoding=UTF-8` para mantener la salida en UTF-8 también al utilizar Java 17 en Windows.

## Ejercicios

| Ejercicio | Vídeo | Tema | Estado |
| --- | --- | --- | --- |
| [1](ejercicios/01-estructura-principal.md) | 4 | Estructuras principales y anatomía de un programa | Completado |
| [2](ejercicios/02-tipos-y-variables.md) | 5 | Variables, tipos de datos e inferencia de tipos | Completado |
| [3](ejercicios/03-uso-variables-y-comentarios.md) | 6 | Uso de variables, inferencia y comentarios | Completado |
| [4](ejercicios/04-operadores.md) | 7 | Operadores en Java | Completado |
| [5](ejercicios/05-declaracion-multiple-y-constantes.md) | 8 | Declaración múltiple y constantes | Completado |
| [6](ejercicios/06-math-promocion-y-api.md) | 9 | Math, promoción de tipos y API | Completado |
| [7](ejercicios/07-casting-y-math.md) | 10 | Clase Math, casting y API | Completado |
| [8](ejercicios/08-metodos-math-biginteger-y-aleatorios.md) | 11 | Math, BigInteger y números aleatorios | Completado |
| [9](ejercicios/09-manipulacion-cadenas.md) | 12 | Manipulación de cadenas y String | Completado |
| [10](ejercicios/10-api-y-paquetes.md) | 13 | API, paquetes e inmutabilidad de String | Completado |
| [11](ejercicios/11-entrada-datos-scanner.md) | 14 | Entrada y salida de datos con Scanner | Completado |
| [12](ejercicios/12-entrada-datos-ventanas.md) | 15 | Entrada de datos con Scanner y JOptionPane | Completado |
| [13](ejercicios/13-condicionales-if.md) | 16 | Mayoría de edad y tramos con if y else if | Completado |
| [14](ejercicios/14-ternario-y-switch.md) | 17 | Operador ternario y dos formas de usar switch | Completado |
| [15](ejercicios/15-break-y-while.md) | 18 | El efecto de break y el bucle while | Completado |
| [16](ejercicios/16-juego-aleatorio.md) | 19 | Adivinar un número del 1 al 100 | Completado |
| [17](ejercicios/17-do-while.md) | 20 | Primera iteración con do-while | Completado |
| [18](ejercicios/18-for-y-correo.md) | 21 | Repeticiones y búsqueda de una arroba | Completado |
| [19](ejercicios/19-correo-y-factorial.md) | 22 | Contar arrobas y calcular factoriales | Completado |
| [20](ejercicios/20-arrays-inicializacion-y-longitud.md) | 23 | Crear arrays, inicializarlos y recorrerlos con length | Completado |
| 21 | 24 | Arrays II y bucle for-each | Pendiente |
| 22 | 25 | Arrays bidimensionales I | Pendiente |
| 23 | 26 | Arrays bidimensionales II | Pendiente |

La sección de programación orientada a objetos queda fuera del alcance inicial.
