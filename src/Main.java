public class Main {
    public static void main(String[] args) {

        final int M = 2;
        final int N = 3;

        BufferCircular buffer = new BufferCircular(5);

        Productor[] productores = new Productor[M];
        Consumidor[] consumidores = new Consumidor[N];

        // crear hilos
        for (int i = 0; i < M; i++)
            productores[i] = new Productor(buffer, i + 1);

        for (int i = 0; i < N; i++)
            consumidores[i] = new Consumidor(buffer, i + 1);

        // iniciar hilos
        for (Productor p : productores) p.start();
        for (Consumidor c : consumidores) c.start();

        // esperar a que terminen
        try {
            for (Productor p : productores) p.join();
            for (Consumidor c : consumidores) c.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Ejecución completada: todos los productores y consumidores han terminado.");
    }
}