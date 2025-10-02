import java.util.ArrayList;
import java.util.List;



class Produtor extends Thread {


    SharedList shared;

    public Produtor(SharedList shared) {
        this.shared = shared;
    }




    public void run() {
        int numero = 0;
        while (true) {
            shared.lista.add(numero);
            System.out.println("Produtor adicionou: " + numero);
            numero++;



            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Produtor interrompido");
            }





        }
    }
}
