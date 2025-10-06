import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Employee class
class Employee {
    private int id;
    private String name;
    private double salary;

    // Constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // Override toString() for better printing
    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }
}

// Main class to demonstrate sorting
public class EmployeeSorter {
    public static void main(String[] args) {
        // Create a list of employees
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "John Doe", 75000.00));
        employees.add(new Employee(102, "Jane Smith", 85000.00));
        employees.add(new Employee(103, "Bob Johnson", 65000.00));
        employees.add(new Employee(104, "Alice Williams", 95000.00));
        employees.add(new Employee(105, "Charlie Brown", 55000.00));

        // Print original list
        System.out.println("Original Employee List:");
        printEmployees(employees);

        // Sort employees by salary using Comparator
        Collections.sort(employees, new SalaryComparator());

        // Print sorted list
        System.out.println("\nEmployees Sorted by Salary (Ascending):");
        printEmployees(employees);

        // Sort in descending order
        Collections.sort(employees, new SalaryComparator().reversed());

        // Print descending order list
        System.out.println("\nEmployees Sorted by Salary (Descending):");
        printEmployees(employees);

        // Alternative: Using lambda expression
        employees.sort((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
        System.out.println("\nEmployees Sorted by Salary (Ascending using Lambda):");
        printEmployees(employees);
    }

    // Helper method to print employees
    private static void printEmployees(List<Employee> employees) {
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }
}

// Comparator class to sort employees by salary
class SalaryComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee e1, Employee e2) {
        // Compare salaries
        return Double.compare(e1.getSalary(), e2.getSalary());
    }
}