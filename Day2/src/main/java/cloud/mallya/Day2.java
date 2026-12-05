package cloud.mallya;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.stream.Stream;

public class Day2 {

    static void main() {

        String path = "roygbv";
        long dist = 0;

        // Lazily generate an unbounded sequence of waypoints on demand,
        // so we never have to precompute or size it up front.
        Iterator<Character> stream = Stream
                .iterate(1, i -> i + 1)
                .map(p -> path.charAt(p % 6))
                .iterator();


        try (Reader program = new BufferedReader(new FileReader("src/main/resources/input.txt"))) {
            // For each target in the program file, keep stepping forward along
            // the path until we reach it, incrementing the distance on every step.
            for (char c : program.readAllAsString().trim().toCharArray()) {
                do {
                    dist++;
                } while (stream.next() != c);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(dist);

    }
}
