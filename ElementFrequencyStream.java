import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ElementFrequencyStream {
    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 4, 6, 4};

        Map<Integer, Long> freqMap = Arrays.stream(arr)
            .boxed() // Convert IntStream to Stream<Integer>
            .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
            ));

        freqMap.forEach((k, v) -> System.out.println(k + " ? " + v));
    }
}
