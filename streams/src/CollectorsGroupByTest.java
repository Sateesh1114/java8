import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsGroupByTest {

    static  void main(){

        List<Person> people = Arrays.asList(
            new Person(25, "Alice"),
            new Person(30, "Bob"),
            new Person(25, "Charlie"),
            new Person(30, "Kathy"),
            new Person(35, "David")
        );


        Map<Integer, List<Person>> peopleByAge = people.stream().collect(Collectors.groupingBy(Person::getAge));

        System.out.println("People grouped by age: " + peopleByAge);

        peopleByAge.forEach((age, persons) -> {
            String names = persons.stream().map(Person::getName).collect(Collectors.joining(", "));
            System.out.println("Age: " + age + ", Names: " + names);
        });


    }
}
