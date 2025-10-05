import java.util.*;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}

public class EmployeeSortExample {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Rahul", 55000));
        employees.add(new Employee(102, "Amit", 45000));
        employees.add(new Employee(103, "Neha", 65000));

        // Sort employees by salary in ascending order
        employees.sort(Comparator.comparingDouble(Employee::getSalary));

        System.out.println("Employees sorted by salary:");
        employees.forEach(System.out::println);
    }
}
