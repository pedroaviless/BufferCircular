import java.util.Random;

public class Productor extends Thread {

    private final BufferCircular buffer;
    private final int id;
    private final Random rnd = new Random();

    public Productor(BufferCircular buffer, int id) {
        this.buffer = buffer;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 15; i++) {
                int valor = rnd.nextInt(100) + 1;

                System.out.println("[PRODUCTOR " + id + "] produce: " + valor);
                buffer.producir(valor);

                Thread.sleep(rnd.nextInt(200));
            }

            // píldora venenosa final
            System.out.println("[PRODUCTOR " + id + "] envía fin de producción y termina.");
            buffer.producir(-1);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
