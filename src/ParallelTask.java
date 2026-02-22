import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParallelTask {
    private final ExecutorService executor = Executors.newFixedThreadPool(3);


    public List<Callable<Integer>> createTasks() {
        return IntStream.rangeClosed(1, 5)
                .mapToObj(i -> (Callable<Integer>) () -> {
                    int square = i * i;
                    System.out.println(Thread.currentThread().getName() + " " + square);
                    return square;
                })
                .toList();
    }

    public List<Future<Integer>> execurteTasks(List<Callable<Integer>> tasks) throws InterruptedException {
        return executor.invokeAll(tasks);
    }

    public void shutdown() {
        executor.shutdown();
    }
}
