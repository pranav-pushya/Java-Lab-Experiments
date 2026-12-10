public class Lab02_CreatingThreads {
    static class Numbers extends Thread {
        public void run() {
            for (int i=1;i<=5;i++) System.out.println(getName()+" "+i);
        }
    }
    static class Letters implements Runnable {
        public void run() {
            for (char c='A';c<='E';c++) System.out.println(Thread.currentThread().getName()+" "+c);
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Thread a = new Numbers();
        Thread b = new Thread(new Letters());
        a.setName("Numbers"); b.setName("Letters");
        a.start(); b.start(); a.join(); b.join();
    }
}
