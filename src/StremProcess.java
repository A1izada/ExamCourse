import java.util.List;
import java.util.stream.Collectors;

public class StremProcess {
    public static List<Integer> processNumber(List<Integer> nums) {
        return nums.stream()
                .filter(x -> x % 2 != 0)
                .map(x -> x * 3)
                .sorted((a, b) -> b - a)
                .collect(Collectors.toList());
    }
}
