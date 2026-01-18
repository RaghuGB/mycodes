import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharFrequencyStream{
    public static void main(String[] args) {
        String input = "raghu gb";

        Map<Character, Long> frequencyMap = input.chars() // IntStream of ASCII values
            .mapToObj(c -> (char) c)                      // Convert to Character Stream
            .filter(c -> c != ' ')                        // Optional: Ignore spaces
            .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
            ));

        frequencyMap.forEach((k, v) -> System.out.println(k + " ? " + v));
    }
}
