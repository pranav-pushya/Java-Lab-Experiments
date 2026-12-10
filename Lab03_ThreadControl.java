public class Lab03_ThreadControl {
    public static void main(String[] args) throws InterruptedException {
        Thread download = new Thread(() -> {
            try {
                System.out.println("Downloading");
                Thread.sleep(300);
                System.out.println("Download complete");
            } catch (InterruptedException e) { System.out.println("Stopped"); }
        });
        Thread open = new Thread(() -> System.out.println("Opening file"));
        Thread backup = new Thread(() -> {
            try { Thread.sleep(3000); System.out.println("Backup complete"); }
            catch (InterruptedException e) { System.out.println("Backup cancelled"); }
        });
        download.start(); download.join();
        open.start(); open.join();
        backup.start(); Thread.sleep(100); backup.interrupt(); backup.join();
    }
}
