import java.util.LinkedList;
public class Lab07_ProducerConsumer {
    static class Buffer {
        LinkedList<Integer> q=new LinkedList<>();
        synchronized void put(int n) throws InterruptedException {
            while(q.size()==2) wait();
            q.add(n); System.out.println("Produced "+n+" "+q); notifyAll();
        }
        synchronized void take() throws InterruptedException {
            while(q.isEmpty()) wait();
            System.out.println("Consumed "+q.removeFirst()+" "+q);
            notify(); // One producer in this example.
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Buffer b=new Buffer();
        Thread p=new Thread(() -> {
            try { for(int i=1;i<=5;i++) b.put(i); }
            catch(InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread c=new Thread(() -> {
            try { for(int i=1;i<=5;i++) b.take(); }
            catch(InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        c.start(); p.start(); c.join(); p.join();
    }
}
