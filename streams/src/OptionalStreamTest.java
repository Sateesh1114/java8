import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalStreamTest {

    static void main() {
        List<String> names = Arrays.asList("John", "Janey", "Jack", "Jillwe", null);

        //OfNullable creates empty Optional
        //isPresent removes null Optional objects
        //Optional get returns the objects
         names.stream().map(Optional::ofNullable).filter(Optional::isPresent).map(Optional::get).forEach(System.out::println);



    }
}
