package ProductorConsumidor;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ColaConcurrente implements Runnable {

    //Esta cola es una cola enlazada: el elemento de atrás enlaza con el de delante
    static Queue<Integer> cola = new ConcurrentLinkedQueue<>();
    //Esta cola es una cola doblemente enlazada
    //Cualquier elemento está enlazado tanto al de delante como al de atrás
    //static Queue<Integer> cola2 = new ConcurrentLinkedDeque<Integer>()

    @Override
    public void run() {
        int numeroAleatorio = (int)(Math.random()*100);
        cola.add(numeroAleatorio);
        for (Integer i : cola) {
            System.out.print(i + ":");
        }
        System.out.println("Tamaño cola: " + cola.size());
    }
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            Thread t = new Thread(new ColaConcurrente());
            t.start();
        }
    }
}
