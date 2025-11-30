import java.util.Random;

public class Productor extends Thread {

    private BufferCircular buffer;
    private int numConsumidores;

    public Productor(BufferCircular buffer, int numConsumidores) {
        this.buffer = buffer;
        this.numConsumidores = numConsumidores;

    }

    @Override
    public void run() {
        Random random = new Random();
        System.out.println("--- PRODUCTOR iniciado ---");

        for (int i = 0; i < 10; i++) {
            int num = random.nextInt(100) + 1;

            try {
                System.out.println("PRODUCTOR Generando ---> " + num);
                buffer.ponerDato(num);
                Thread.sleep(700);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        for (int i = 0; i < numConsumidores; i++) {
            try {
                System.out.println("PRODUCTOR Señal de fin enviada para consumidor " + (i+1));
                buffer.ponerDato(-1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
        System.out.println("--- PRODUCTOR FINALIZA ---");
    }

}
