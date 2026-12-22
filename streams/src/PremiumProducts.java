import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PremiumProducts {

    void main(){
        List<Product> products = Arrays.asList(
                new Product("A", 100.0),
                new Product("B", 200.0),
                new Product("C", 300.0));

            Optional<List<String>> premiumProducts = Optional.of(products.stream()
                .filter(p -> p.getPrice() > 150.0)
                .map(Product::getName)
                .collect(Collectors.toList()));

        if(premiumProducts.isPresent()){
            System.out.println("Premium Products"+premiumProducts.toString());
        }

        premiumProducts.ifPresent(list -> list.forEach(System.out::println));

    }
}
