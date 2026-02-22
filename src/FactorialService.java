import java.util.concurrent.Callable;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;


public class FactorialService {


    private final ExecutorService executor;

    public FactorialService(int threadCount) {
        this.executor = Executors.newFixedThreadPool(threadCount);
    }

    public long calculateSum(List<Integer> numbers) {

        try {

            List<Future<Long>> futures = numbers.stream()
                    .map(number -> executor.submit(() -> factorial(number)))
                    .collect(Collectors.toList());

            return futures.stream()
                    .mapToLong(future -> {
                        try {
                            return future.get();
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .sum();

        } finally {
            executor.shutdown();
        }
    }

    private long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
