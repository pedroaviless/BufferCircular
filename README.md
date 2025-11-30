# BufferCircular – Productor/Consumidor en Java

Este proyecto implementa el patrón Productor–Consumidor en Java usando:

- Un buffer circular de capacidad fija.
- Hilos (`Thread`) para productor y consumidores.
- Semáforos (`Semaphore`) para sincronización.

Está pensado como práctica de concurrencia para PSP.

---

## Descripción

El programa simula:

- Un hilo Productor que:
  - Genera números aleatorios entre 1 y 100.
  - Los introduce en un buffer circular compartido.
  - Al terminar, envía una señal de fin (`-1`) para cada consumidor.

- Varios hilos Consumidor que:
  - Extraen números del buffer.
  - Muestran por pantalla el valor consumido.
  - Cuando reciben un `-1`, interpretan que no habrá más datos y terminan.

La ejecución finaliza cuando el productor y todos los consumidores han terminado.

---

## Estructura del proyecto

Clases principales:

- `BufferCircular`
  - Implementa un buffer circular de enteros con capacidad fija.
  - Atributos principales:
    - `int[] datos`
    - `int in`, `int out`
    - `int capacidad`
    - `Semaphore mutex`
    - `Semaphore hayHueco`
    - `Semaphore hayDato`
  - Métodos:
    - `ponerDato(int valor)`: el productor introduce un dato.
    - `recogerDato()`: los consumidores extraen un dato.

- `Productor` (extends `Thread`)
  - Genera varios números aleatorios.
  - Llama a `buffer.ponerDato(num)` para insertarlos en el buffer.
  - Al finalizar, introduce tantas “píldoras venenosas” (`-1`) como consumidores haya, para indicar el fin.

- `Consumidor` (extends `Thread`)
  - En un bucle:
    - Llama a `buffer.recogerDato()`.
    - Si el valor es distinto de `-1`, lo muestra por pantalla.
    - Si el valor es `-1`, muestra un aviso de fin y termina el hilo.

- `Main`
  - Crea el `BufferCircular` (por ejemplo, capacidad 5).
  - Crea un productor y varios consumidores (por ejemplo, 3).
  - Lanza todos los hilos con `start()`.
  - Espera a que terminen con `join()`.
  - Muestra un mensaje final indicando que la ejecución ha acabado correctamente.

---

## Sincronización con semáforos

En `BufferCircular` se usan tres semáforos:

- `mutex` (inicializado a 1):
  - Garantiza exclusión mutua en la sección crítica.
  - Protege el acceso a `datos`, `in` y `out`.

- `hayHueco` (inicializado a `capacidad`):
  - Cuenta cuántos huecos libres hay en el buffer.
  - El productor hace `hayHueco.acquire()` antes de escribir.
  - El consumidor hace `hayHueco.release()` después de leer.

- `hayDato` (inicializado a 0):
  - Cuenta cuántos datos disponibles hay en el buffer.
  - El consumidor hace `hayDato.acquire()` antes de leer.
  - El productor hace `hayDato.release()` después de escribir.

Esto evita:

- Que el productor escriba cuando el buffer está lleno.
- Que los consumidores lean cuando el buffer está vacío.
- Condiciones de carrera sobre el array y los índices.

---

## Ejecución

1. Compilar el proyecto (por ejemplo desde IntelliJ o con `javac`).
2. Ejecutar la clase `Main`.
3. Observar en la consola mensajes del tipo:

   - `[PRODUCTOR] Genera: X`
   - `CONSUMIDOR: 1 Recoge ---> X`
   - `CONSUMIDOR :2 Recibe señal de fin`
   - `TODOS LOS HILOS HAN FINALIZADO`

---

## Posibles mejoras

- Añadir más de un productor.
- Cambiar la capacidad del buffer y observar el comportamiento.
- Contar cuántos datos consume cada consumidor.
- Guardar logs en un fichero en lugar de imprimir por consola.
