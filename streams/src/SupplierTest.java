import java.util.Random;
import java.util.function.Supplier;

//takes no input but returns output
public class SupplierTest {
    static void main() {
        Supplier<Integer> s = () -> new Random().nextInt(199)+100;

        System.out.println(s.get());
        System.out.println(s.get());
    }
}
