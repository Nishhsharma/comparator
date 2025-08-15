import java.util.*;

// Employee Class
class Employee {
    private String name;
    private int age;
    private double salary;

    // Constructor
    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    // toString method for display
    @Override
    public String toString() {
        return "Employee [Name=" + name + ", Age=" + age + ", Salary=" + salary + "]";
    }
}

public class EmployeeSortExample {
    public static void main(String[] args) {
        // Create ArrayList of Employees
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("John", 30, 50000));
        employees.add(new Employee("Alice", 25, 75000));
        employees.add(new Employee("Bob", 28, 60000));
        employees.add(new Employee("David", 35, 45000));

        // Sort by Salary (Descending)
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.getSalary(), e1.getSalary()); // Descending
            }
        });

        System.out.println("Sorted by Salary (Descending):");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // Sort by Name (Ascending)
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.getName().compareTo(e2.getName()); // Ascending
            }
        });

        System.out.println("\nSorted by Name (Ascending):");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
} 
