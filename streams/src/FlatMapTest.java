
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatMapTest {
    static void main() {
        List<List<String>> classes = Arrays.asList(
                Arrays.asList("Alice", "Bob"),
                Arrays.asList("Charlie", "David")
        );

// Using map -> produces Stream<Stream<String>>
        List<Stream<String>> mapped = classes.stream()
                .map(List::stream)
                .toList();
        System.out.println("mapped: "+mapped);

// Using flatMap -> produces Stream<String>
        List<String> allStudents = classes.stream()
                .flatMap(List::stream)
                .toList();

        System.out.println("allStudents: "+allStudents); // [Alice, Bob, Charlie, David]
    }
}
