import java.util.concurrent.*;
public class Lab09_CallableFuture {
    public static void main(String[] args) throws Exception {
        ExecutorService pool=Executors.newFixedThreadPool(3);
        Callable<Integer> square=() -> 6*6;
        Callable<Integer> cube=() -> 3*3*3;
        Callable<Integer> sum=() -> {
            int total=0;
            for(int i=1;i<=5;i++) total+=i;
            return total;
        };
        Future<Integer> a=pool.submit(square), b=pool.submit(cube), c=pool.submit(sum);
        System.out.println(a.get()); System.out.println(b.get()); System.out.println(c.get());
        pool.shutdown();
        ScheduledExecutorService timer=Executors.newSingleThreadScheduledExecutor();
        timer.schedule(() -> System.out.println("Reminder"),1,TimeUnit.SECONDS);
        timer.shutdown(); timer.awaitTermination(5,TimeUnit.SECONDS);
    }
}
