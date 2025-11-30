public class Consumidor extends Thread {

    private final BufferCircular buffer;
    private final int id;

    public Consumidor(BufferCircular buffer, int id) {
        this.buffer = buffer;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            while (true) {

                int valor = buffer.consumir();

                if (valor == -1) {
                    System.out.println("[CONSUMIDOR " + id + "] recibe señal de fin y termina.");
                    buffer.producir(-1);
                    break; // fin del consumidor
                }

                System.out.println("[CONSUMIDOR " + id + "] consume: " + valor);
                Thread.sleep(150);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
