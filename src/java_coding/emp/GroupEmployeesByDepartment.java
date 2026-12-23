package java_coding.emp;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupEmployeesByDepartment {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 75000),
                new Employee(2, "Bob", "HR", 55000),
                new Employee(3, "Charlie", "IT", 90000),
                new Employee(4, "David", "Finance", 80000),
                new Employee(5, "Eva", "HR", 65000),
                new Employee(6, "Frank", "Finance", 95000)
        );
        Map<String, List<Employee>> employeesByDepartment = employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));
        employeesByDepartment.forEach((department, empList) -> {
            System.out.println("\nDepartment: " + department);
            empList.forEach(System.out::println);
        });
    }
}