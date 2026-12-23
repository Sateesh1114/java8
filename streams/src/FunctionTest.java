import java.util.List;
import java.util.function.Function;

public class FunctionTest {

    static void main() {

        //Function here has String input and Integer output
        Function<String, Integer> f = a -> a.length();

        List<String> names = List.of("John", "Janey", "Jack", "Jillwe");
        names.stream().map(f).forEach(System.out::println);
    }
}
