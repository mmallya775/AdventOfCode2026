package cloud.mallya;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 {
    static void main() {

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("src/main/resources/input.txt"))) {

            Set<Map.Entry<Integer, Long>> inputs = bufferedReader
                    .lines()
                    .map(Integer::parseInt)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .entrySet();

            // Part 1
            int part1 = inputs.stream()
                    .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                    .limit(3)
                    .mapToInt(Map.Entry::getKey)
                    .reduce(1, Math::multiplyExact);

            // Part 2
            int part2 = inputs.stream()
                    .sorted(Map.Entry.comparingByValue())
                    .limit(3)
                    .mapToInt(Map.Entry::getKey)
                    .reduce(1, Math::multiplyExact);

            System.out.printf("Part 1: %d , Part 2: %d", part1, part2);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
