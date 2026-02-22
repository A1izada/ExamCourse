import java.util.List;
import java.util.stream.Collectors;

public class Task24 {

    public List<Integer> process(List<Integer> numbers){
        return numbers.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x * 2)
                .collect(Collectors.toList());

    }
}
