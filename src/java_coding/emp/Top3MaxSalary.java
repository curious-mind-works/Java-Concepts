package java_coding.emp;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Top3MaxSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 75000),
                new Employee(2, "Bob", "HR", 55000),
                new Employee(3, "Charlie", "IT", 90000),
                new Employee(4, "David", "Finance", 80000),
                new Employee(5, "Eva", "HR", 65000),
                new Employee(6, "Frank", "Finance", 95000)
        );
        List<Employee> top3Employees = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("Top 3 Highest Paid Employees:");
        top3Employees.forEach(System.out::println);
    }
}
