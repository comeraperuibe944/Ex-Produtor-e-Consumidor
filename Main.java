import java.util.ArrayList;
import java.util.List;



public class Main {


    public static void main(String ... args) {

        //cria a lista
        SharedList lista = new SharedList();

        //cria objeto da classe que escreve numeros na lista
        Produtor p = new Produtor(lista);

        //cria objeto da classe que lê numeros da lista
        Consumidor c = new Consumidor(lista);

        //inicia as duas threads
        p.start();
        c.start();
    }
}
