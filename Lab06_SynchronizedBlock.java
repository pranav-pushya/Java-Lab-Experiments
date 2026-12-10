public class Lab06_SynchronizedBlock {
    static class Printer {
        void printBlock(String text) {
            System.out.println("Preparing "+text);
            synchronized(this) {
                System.out.print("["); System.out.println(text+"]");
            }
        }
        synchronized void printMethod(String text) {
            System.out.print("["); System.out.println(text+"]");
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Printer p=new Printer();
        Thread a=new Thread(() -> p.printBlock("Math notes"));
        Thread b=new Thread(() -> p.printBlock("Java notes"));
        a.start(); b.start(); a.join(); b.join();
        Thread c=new Thread(() -> p.printMethod("DBMS notes"));
        Thread d=new Thread(() -> p.printMethod("AI notes"));
        c.start(); d.start(); c.join(); d.join();
    }
}
