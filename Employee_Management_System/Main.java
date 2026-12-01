
import java.util.*;
import java.util.function.*;

class Employee {

    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Id:" + id + " Name:" + name + " Salary:" + salary);
    }
}

public class Main {

    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "Khushi", 50000));
        list.add(new Employee(2, "Riya", 30000));
        list.add(new Employee(3, "Pranshi", 70000));

        Predicate<Employee> p = e -> e.salary > 40000;

        System.out.println("Employees with salary greater than 40000:");
        for (Employee e : list) {
            if (p.test(e)) {
                e.display();
            }
        }

        Function<Employee, String> upperCaseName = e -> e.name.toUpperCase();
        System.out.println("\nEmployee names in uppercase:");
        for (Employee e : list) {
            System.out.println(upperCaseName.apply(e));
        }

        Consumer<Employee> details = e -> e.display();
        System.out.println("\nEmployee details:");
        for (Employee e : list) {
            details.accept(e);
        }

        Supplier<String> s = () -> "Default";
        System.out.println("\nDefault name: " + s.get());

        System.out.println("\nEmployee Names:");
        list.forEach(Main::showName);
    }

    static void showName(Employee e) {
        System.out.println(e.name);
    }
}
