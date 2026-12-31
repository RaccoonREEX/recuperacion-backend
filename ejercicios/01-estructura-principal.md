# Ejercicio 1: estructura principal de un programa

**Vídeo del curso:** 4, Estructuras principales. [Ver lección](https://www.youtube.com/watch?v=w2RMHSNZe-k).

**Código:** [PrimeraClase.java](../src/ejercicio01/PrimeraClase.java).

## Qué se practica

El vídeo analiza el programa mínimo de consola que muestra un saludo. En este ejercicio se reproduce esa práctica y se comenta la función de la clase, del método `main`, de las llaves y de la instrucción de salida.

1. Declarar la clase pública `PrimeraClase` en un archivo con el mismo nombre.
2. Escribir el método `public static void main(String[] args)`.
3. Mostrar `Hola mundo` mediante `System.out.println`.
4. Compilar el archivo y ejecutar el resultado con la máquina virtual de Java.

El paquete `ejercicio01` permite mantener este ejercicio separado de los demás dentro del mismo proyecto.

## Compilar y ejecutar

Desde la carpeta principal del repositorio:

```sh
javac -encoding UTF-8 -d build src/ejercicio01/PrimeraClase.java
java -cp build ejercicio01.PrimeraClase
```

Resultado esperado:

```text
Hola mundo
```

`javac` transforma el código fuente `.java` en bytecode `.class`. El comando `java` ejecuta la clase compilada en la JVM. La opción `-d build` coloca el resultado en una carpeta que no se sube al repositorio.

## Para repasar a mano

Cambiar el saludo, volver a compilar y comprobar el cambio en consola. Quitar temporalmente el punto y coma o una llave permite observar los errores del compilador; después hay que restaurarlos.

**Aclaración de sintaxis:** `public`, `class`, `static` y `void` son palabras reservadas. `System` y `String` son nombres de clases; `main`, `out` y `println` son identificadores. Distintas clases pueden tener su propio `main`: al ejecutar se elige la clase de entrada.
