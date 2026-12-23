import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeServiceOptional {

    private  List<Employee> employees ;

    public EmployeeServiceOptional(List<Employee> employees) {
        this.employees = employees;
    }
    public  EmployeeServiceOptional(){}

/*

    public Employee geEmp(int id){

        for(Employee e: employees){
            if(e.getId() == id){
                return e;
            }
        }
        return null;
    }
*/

    public Optional<Employee> getEmployee(int id) {
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .peek(employee -> System.out.println("Found employee: " + employee.getName()))
                .findFirst();
    }

    static void main(String[] args) {

        EmployeeServiceOptional a = new EmployeeServiceOptional(List.of(
                new Employee(1, "Alice"),
                new Employee(2, "Bob"),
                new Employee(3, "Charlie")));

        a.getEmployee(2).ifPresent(employee -> System.out.println("Employee found: " + employee.getName()));

        List<String> l = List.of("Alice", "Bob", "Charlie","Alice");
        System.out.println(l.stream().collect(Collectors.joining(", ")));

        System.out.println(l.stream().collect(Collectors.toList()));
        System.out.println(l.stream().collect(Collectors.toSet()));
    }
}
