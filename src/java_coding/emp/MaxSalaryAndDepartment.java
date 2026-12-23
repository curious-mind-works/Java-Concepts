package java_coding.emp;

import java.util.*;
import java.util.stream.Collectors;

public class MaxSalaryAndDepartment {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 75000),
                new Employee(2, "Bob", "HR", 55000),
                new Employee(3, "Charlie", "IT", 90000),
                new Employee(4, "David", "Finance", 80000),
                new Employee(5, "Eva", "HR", 65000),
                new Employee(6, "Frank", "Finance", 95000)
        );
        Map<String, Double> highestPaidByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                emp -> emp.map(Employee::getSalary).orElse(0.0)
                        )
                ));
        highestPaidByDept.forEach((department, salary) ->
                System.out.println("Department: " + department + " | Max Salary: " + salary)
        );
    }
}
