import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamToGroup {
    List<String> names = List.of("Ali", "Aysel", "Murad", "Nigar", "Amin");

    public static Map<Character, Long> groupByLetter(List<String> names) {
        return names.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0),
                        Collectors.counting()));
    }

}

