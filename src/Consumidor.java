public class Consumidor extends Thread {

    private BufferCircular buffer;
    private int id;

    public Consumidor(BufferCircular buffer, int id) {
        this.buffer = buffer;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int dato = buffer.recogerDato();

                if (dato == -1) {
                    System.out.println("CONSUMIDOR :" + id + " Recibe señal de fin");
                    break;
                }
                System.out.println("CONSUMIDOR: " + id + " Recoge ---> " + dato);
                Thread.sleep(300);


            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}