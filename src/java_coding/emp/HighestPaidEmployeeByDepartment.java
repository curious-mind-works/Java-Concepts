package java_coding.emp;

import java.util.*;
import java.util.stream.Collectors;

public class HighestPaidEmployeeByDepartment {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 75000),
                new Employee(2, "Bob", "HR", 55000),
                new Employee(3, "Charlie", "IT", 90000),
                new Employee(4, "David", "Finance", 80000),
                new Employee(5, "Eva", "HR", 65000),
                new Employee(6, "Frank", "Finance", 95000)
        );
        Map<String, Optional<Employee>> highestPaidByDept = employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment,
                                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        highestPaidByDept.forEach((department, employee) -> {
            System.out.println("\nDepartment: " + department);
            employee.ifPresent(System.out::println);
        });
    }
}