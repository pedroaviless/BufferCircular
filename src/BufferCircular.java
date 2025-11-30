import java.util.concurrent.Semaphore;

public class BufferCircular {

    private int[] datos;
    private int in = 0;
    private int out = 0;
    private int capacidad;

    Semaphore mutex;
    Semaphore hayHueco;
    Semaphore hayDato;

    public BufferCircular(int capacidad) {
        this.capacidad = capacidad;
        datos = new int[capacidad];
        this.mutex = new Semaphore(1);
        this.hayHueco = new Semaphore(capacidad);
        this.hayDato = new Semaphore(0);
    }

    public void ponerDato(int valor) throws InterruptedException {

        hayHueco.acquire(); // 1) esperar a que haya al menos un hueco libre
        mutex.acquire(); // 2) entrar en sección crítica

        datos[in] = valor; // 3) escribir dato en la posición 'in'
        in = (in + 1) % capacidad; // 4) avanzar índice de escritura de forma circular

        mutex.release(); // 5) salir de sección crítica
        hayDato.release(); // 6) señalar que ahora hay un dato más disponible

    }

    public int recogerDato() throws InterruptedException {

        hayDato.acquire(); // 1) esperar a que haya al menos un dato disponible
        mutex.acquire(); // 2) entrar en sección crítica

        int valor = datos[out]; // 3) leer dato en la posición 'out'
        out = (out + 1) % capacidad; // 4 ) avanzar índice de lectura circular

        mutex.release(); // 5) salir de sección crítica
        hayHueco.release(); // 6) señalar que hay un hueco libre más

        return valor; // 7) devolver dato leído
    }
}
