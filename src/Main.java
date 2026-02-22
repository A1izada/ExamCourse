import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {
        List<Integer> nums = List.of(3, 10, 15, 20, 7, 8);ß
        List<Integer> result = StremProcess.processNumber(nums);
        System.out.println(result);

        List<String> names = List.of("Ali", "Aysel", "Murad", "Nigar", "Amin");
        Map<Character, Long> gruped = StreamToGroup.groupByLetter(names);
        System.out.println(gruped);

        ParallelTask tasks = new ParallelTask();
        try {
            List<Future<Integer>> results = tasks.executeTasks(tasks.createTasks());
            for (Future<Integer> future : results) {
                System.out.print(future.get());
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            tasks.shutdown();
        }

        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        Task24 task24 = new Task24();
        List<Integer> result4 = task24.process(numbers);
        System.out.println(result4);

        List<Integer> numbers2 = List.of(1, 2, 3, 4, 5, 6);
        FactorialService service = new FactorialService(4);
        long sum = service.calculateSum(numbers2);
        System.out.print(sum);
    }

}