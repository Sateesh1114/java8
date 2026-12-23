import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

//takes input and returns no output
public class ConsumerTest {
    static void main() {
        Consumer<String> c = s -> System.out.println("procesing "+s);
        List<String> s = Arrays.asList("one", "two", "three");

        s.forEach(c);

    }
}
