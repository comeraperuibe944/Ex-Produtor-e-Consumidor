import java.util.ArrayList;
import java.util.List;



class Consumidor extends Thread {
    SharedList shared;

    public Consumidor(SharedList shared) {
        this.shared = shared;
    }

    public void run() {
        while (true) {
            if (!shared.lista.isEmpty()) {
                int valor = shared.lista.remove(0);
                System.out.println("Consumidor pegou: " + valor);
            }




            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                System.out.println("Consumidor interrompido");
            }






        }
    }
}
