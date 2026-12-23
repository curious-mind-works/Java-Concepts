package java_coding.basicQuestion;

import java.util.*;

public class Employee {

    // ✅ Inner class Employee
    static class Employees {
        String name;
        long mobileNo;
        int empid;
        int Salary;

        public Employees(String name, long mobileNo, int empid, int Salary) {
            this.name = name;
            this.mobileNo = mobileNo;
            this.empid = empid;
            this.Salary = Salary;
        }

        public int getSalary() {
            return Salary;
        }
    }

    public static void main(String[] args) {
        List<Employees> employees = Arrays.asList(
                new Employees("Avinash", 9876543210L, 101, 50000),
                new Employees("Ravi", 9876543211L, 102, 70000),
                new Employees("Sneha", 9876543212L, 103, 60000)
        );

        // ✅ Find max salary using Streams
        int maxSalary = employees.stream()
                .mapToInt(Employees::getSalary)
                .max()
                .orElseThrow();

        System.out.println("Maximum Salary: " + maxSalary);

        // ✅ If you want the employee with max salary
        Employees maxEmp = employees.stream()
                .max(Comparator.comparingInt(Employees::getSalary))
                .orElseThrow();

        System.out.println("Employee with Max Salary: " + maxEmp.name + " (" + maxEmp.Salary + ")");
    }
}