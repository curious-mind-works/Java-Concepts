package java_coding.emp;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeesAboveAverageSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 75000),
                new Employee(2, "Bob", "HR", 55000),
                new Employee(3, "Charlie", "IT", 90000),
                new Employee(4, "David", "Finance", 80000),
                new Employee(5, "Eva", "HR", 65000),
                new Employee(6, "Frank", "Finance", 95000)
        );
        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
        List<Employee> highEarners = employees.stream()
                .filter(emp -> emp.getSalary() > averageSalary)
                .collect(Collectors.toList());

        System.out.println("Average Salary: " + averageSalary);
        System.out.println("\nEmployees earning more than average salary:");
        highEarners.forEach(System.out::println);
    }
}

