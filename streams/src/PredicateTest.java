import java.util.List;
import java.util.function.Predicate;

public class PredicateTest {
    static void main() {
        Predicate<Integer> p = num -> num%2 ==0;
    List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
        numbers.stream().filter(p).forEach(System.out::println);

    }
}
