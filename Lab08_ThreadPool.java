import java.util.concurrent.*;
public class Lab08_ThreadPool {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool=Executors.newFixedThreadPool(2);
        for(int i=1;i<=5;i++) {
            int page=i;
            pool.submit(() -> System.out.println("Page "+page+" by "+Thread.currentThread().getName()));
        }
        pool.shutdown();
        if(pool.awaitTermination(5,TimeUnit.SECONDS)) System.out.println("Done");
    }
}
