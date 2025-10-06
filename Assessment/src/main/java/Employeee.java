public final class Employeee  {
    private final int id;
    private final String name;
    private final double salary;

    // Constructor to initialize all fields
    public Employeee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // Override toString() for better readability
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    // Override equals() and hashCode() for proper object comparison
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employeee employee = (Employeee) o;
        return id == employee.id &&
                Double.compare(employee.salary, salary) == 0 &&
                name.equals(employee.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, name, salary);
    }

    // Main method to demonstrate immutability
    public static void main(String[] args) {
        // Create an immutable Employee object
        Employeee emp = new Employeee(101, "John Doe", 75000.00);

        // Print employee details
        System.out.println("Original Employee: " + emp);

        // Attempt to modify fields (will cause compilation errors)
        // emp.id = 102;          // Error: cannot assign a value to final variable id
        // emp.name = "Jane Doe"; // Error: cannot assign a value to final variable name
        // emp.salary = 80000;    // Error: cannot assign a value to final variable salary

        // Demonstrate object creation with same values
        Employeee emp2 = new Employeee(101, "John Doe", 75000.00);
        System.out.println("New Employee: " + emp2);

        // Test equality
        System.out.println("Are employees equal? " + emp.equals(emp2));
    }
}
