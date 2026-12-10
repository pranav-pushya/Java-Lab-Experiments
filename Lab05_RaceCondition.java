public class Lab05_RaceCondition {
    static class Tickets {
        int sold;
        void unsafe() {
            int old = sold;
            Thread.yield();
            sold = old+1;
        }
        synchronized void safe() { sold++; }
    }
    static void test(boolean sync) throws InterruptedException {
        Tickets t = new Tickets();
        Runnable task = () -> {
            for(int i=0;i<10000;i++) {
                if(sync) t.safe(); else t.unsafe();
            }
        };
        Thread a=new Thread(task), b=new Thread(task);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Expected 20000, actual "+t.sold);
    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Unsafe"); test(false);
        System.out.println("Safe"); test(true);
    }
}
