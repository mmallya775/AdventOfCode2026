package cloud.mallya;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.stream.Stream;

public class Day2 {

    static void main() {

        // The path
        String path = "roygbv";

        String fileInput = inputFileContent("src/main/resources/input.txt");

        long solPart1 = partOne(fileInput, path);
        long solPart2 = partTwo(fileInput, path);

        System.out.println(solPart1);
        System.out.println(solPart2);
    }

    static String inputFileContent(String filePath) {
        try (Reader program = new BufferedReader(new FileReader(filePath))) {
            return program.readAllAsString().trim();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static long partOne(String inputString, String path) {

        int dist = 0;

        // Lazily generate an unbounded sequence of waypoints on demand,
        // so we never have to precompute or size it up front.
        Iterator<Character> stream =
                Stream.iterate(1, i -> i + 1).map(p -> path.charAt(p % 6)).iterator();

        // walk through the path lazy sequence until all my characters are accounted for
        for (char c : inputString.toCharArray()) {
            do {
                dist++;
            } while (stream.next() != c);
        }

        return dist;
    }

    static long partTwo(String inputString, String path) {
        StringBuilder s = new StringBuilder();
        Map<Character, Integer> freqs = new HashMap<>();
        long dist = 0;
        StringBuilder newPath = new StringBuilder();

        // Program starts at red waypoint so it should always startoff with r
        s.append(path.charAt(0));

        // Then insert everything in reverse until index 1
        for (int i = path.length() - 1; i > 0; i--) {
            s.append(path.charAt(i));
        }

        // Build a hashmap of counts of each waypoint of input file
        for (char c : inputString.toCharArray()) {
            freqs.merge(c, 1, Integer::sum);
        }

        // Modify the program according to the sort order in String s.
        // We use counts in freqs to determine how many repeated characters to insert.
        for (char c : s.toString().toCharArray()) {
            int counts = freqs.getOrDefault(c, 0);
            newPath.repeat(String.valueOf(c), counts);
        }

        // Lazily generate an unbounded sequence of waypoints on demand,
        // so we never have to precompute or size it up front.
        Iterator<Character> stream =
                Stream.iterate(1, i -> i + 1).map(p -> path.charAt(p % 6)).iterator();

        // walk through until all characters of new path is accounted for
        for (char c : newPath.toString().toCharArray()) {
            do {
                dist++;
            } while (stream.next() != c);
        }

        return dist;
    }
}
