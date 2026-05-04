package Day17;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringCount {
    public static void main(String[] args) {

        List<String> world = Arrays.asList(
                "The", "day", "Today", "is", "a",
                "very", "very", "very", "cold", "day"
        );

        Map<String, Long> newworld =
                world.stream()
                     .collect(Collectors.groupingBy(
                             Function.identity(),
                             Collectors.counting()
                     ));

        System.out.println(newworld);
    }
}
