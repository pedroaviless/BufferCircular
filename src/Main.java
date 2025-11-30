
public class Main {
    public static void main(String[] args) {

        final int NUM_CONSUMIDORES = 3;

        BufferCircular buffer = new BufferCircular(5);
        Productor productor = new Productor(buffer, NUM_CONSUMIDORES);
        Consumidor[] consumidores = new Consumidor[NUM_CONSUMIDORES];

        for (int i = 0; i < NUM_CONSUMIDORES; i++) {
            consumidores[i] = new Consumidor(buffer, i + 1);
        }

        productor.start();
        for (Consumidor c : consumidores) {
            c.start();
        }
        try {
            productor.join();
            for (Consumidor c : consumidores) {
                c.join();
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("TODOS LOS HILOS HAN FINALIZADO");

    }
}