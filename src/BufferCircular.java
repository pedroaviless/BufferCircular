import java.util.concurrent.Semaphore;

public class BufferCircular {

    private final int[] buffer;
    private final int capacidad;
    private int in = 0;
    private int out = 0;

    private final Semaphore mutex = new Semaphore(1);
    private final Semaphore hayHueco;
    private final Semaphore hayDato = new Semaphore(0);

    public BufferCircular(int capacidad) {
        this.capacidad = capacidad;
        this.buffer = new int[capacidad];
        this.hayHueco = new Semaphore(capacidad);
    }

    public void producir(int valor) throws InterruptedException {
        hayHueco.acquire();     // esperar si no hay hueco
        mutex.acquire();        // entrar sección crítica

        buffer[in] = valor;
        in = (in + 1) % capacidad;

        mutex.release();        // salir sección crítica
        hayDato.release();      // hay un dato disponible
    }

    public int consumir() throws InterruptedException {
        hayDato.acquire();      // esperar si no hay datos
        mutex.acquire();        // entrar sección crítica

        int valor = buffer[out];
        out = (out + 1) % capacidad;

        mutex.release();        // salir sección crítica
        hayHueco.release();     // hay un hueco libre

        return valor;
    }
}
