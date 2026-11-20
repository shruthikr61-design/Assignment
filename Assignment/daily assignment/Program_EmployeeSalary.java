
import java.util.ArrayList;
import java.util.Comparator;
import java.util.*;

class Employee1 {
    String name;
    double salary;

    Employee1(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Program_EmployeeSalary {


    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Employee1> employees = new ArrayList<>();

        // Add employee objects
        employees.add(new Employee1("Rahul", 50000));
        employees.add(new Employee1("Priya", 70000));
        employees.add(new Employee1("Amit", 60000));

        // 1. Sort by salary in ascending order
        System.out.println("Ascending Order:");

        employees.stream()
                .sorted(Comparator.comparingDouble(e -> e.salary))
                .forEach(e ->
                    System.out.println(e.name + " - " + e.salary)
                );

        // 2. Sort by salary in descending order
        System.out.println("\nDescending Order:");

        employees.stream()
                .sorted(Comparator.comparingDouble(
                    (Employee1 e) -> e.salary).reversed())
                .forEach(e ->
                    System.out.println(e.name + " - " + e.salary)
                );

        // 3. Calculate total salary
        double totalSalary = employees.stream()
                .mapToDouble(e -> e.salary)
                .sum();

        System.out.println("\nTotal Salary: " + totalSalary);
    }
}