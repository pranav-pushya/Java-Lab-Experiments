public class Lab04_ThreadStates {
    static class Worker extends Thread {
        public void run() {
            System.out.println("Running: "+getState());
            try { Thread.sleep(500); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Worker t = new Worker();
        System.out.println(t.getState());
        t.setPriority(6);
        System.out.println("Priority: "+t.getPriority());
        t.start();
        while(t.isAlive() && t.getState()!=Thread.State.TIMED_WAITING) Thread.sleep(1);
        System.out.println(t.getState());
        t.join();
        System.out.println(t.getState());
        Worker d = new Worker();
        d.setDaemon(true);
        System.out.println("Daemon: "+d.isDaemon());
        d.start(); d.join();
    }
}
