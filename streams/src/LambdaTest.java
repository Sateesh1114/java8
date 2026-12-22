import java.util.Arrays;
import java.util.List;

public class LambdaTest
{
    public static void main(String[] args) {
        List<String> bookings = Arrays.asList("CONFIRMED", "CANCELLED",
                "CONFIRMED");
        Long l = bookings.stream()
                .filter(status -> status.equals("CONFIRMED")).count();
                //.forEach(System.out::println);

        System.out.println(l);

    }
}
