/*
 * Employee Management System
 * Demonstrates: Inheritance, static and instance methods,
 * constructors and polymorphism.
 */

// Parent class (superclass)
class Employee {
    // Static variables are shared by all objects
    private static int employeeCount = 0;
    private static final String COMPANY_NAME = "TechNova Solutions";

    // Instance variables belong to each object
    private final int id;
    private final String name;
    protected final double baseSalary;

    // CONSTRUCTOR
    Employee(String name, double baseSalary) {
        employeeCount++;
        this.id = employeeCount;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // STATIC METHODS: called using the class name
    static int getEmployeeCount() {
        return employeeCount;
    }

    static String getCompanyName() {
        return COMPANY_NAME;
    }

    // INSTANCE METHODS: called on an object
    double calculateSalary() {
        return baseSalary;
    }

    String getRole() {
        return "Employee";
    }

    void displayDetails() {
        System.out.println("ID     : " + id);
        System.out.println("Name   : " + name);
        System.out.println("Role   : " + getRole());
        System.out.printf("Salary : Rs. %.2f%n", calculateSalary());
    }

    // COMPILE-TIME POLYMORPHISM: method overloading
    void work() {
        System.out.println(name + " is working.");
    }

    void work(int hours) {
        System.out.println(name + " worked for " + hours + " hours.");
    }
}

// INHERITANCE: Developer "is an" Employee
class Developer extends Employee {
    private final String language;

    Developer(String name, double baseSalary, String language) {
        super(name, baseSalary); // calls the parent constructor
        this.language = language;
    }

    // RUNTIME POLYMORPHISM: method overriding
    @Override
    double calculateSalary() {
        return baseSalary + 10000; // technical allowance
    }

    @Override
    String getRole() {
        return "Developer (" + language + ")";
    }
}

// INHERITANCE: Manager "is an" Employee
class Manager extends Employee {
    private final int teamSize;

    Manager(String name, double baseSalary, int teamSize) {
        super(name, baseSalary);
        this.teamSize = teamSize;
    }

    @Override
    double calculateSalary() {
        return baseSalary + teamSize * 2000; // bonus per team member
    }

    @Override
    String getRole() {
        return "Manager (team of " + teamSize + ")";
    }
}

// MULTILEVEL INHERITANCE: Intern -> Developer -> Employee
class Intern extends Developer {
    Intern(String name, double stipend, String language) {
        super(name, stipend, language);
    }

    @Override
    double calculateSalary() {
        return baseSalary; // interns get no allowance
    }

    @Override
    String getRole() {
        return "Intern " + super.getRole(); // reuses the parent method
    }
}

// Main class
public class EmployeeManagement {
    public static void main(String[] args) {
        System.out.println("===== " + Employee.getCompanyName() + " =====");

        // Parent type reference, child class objects
        Employee[] staff = {
            new Employee("Ravi", 30000),
            new Developer("Priya", 50000, "Java"),
            new Manager("Amit", 70000, 5),
            new Intern("Neha", 15000, "Python")
        };

        double totalPayroll = 0;

        // The method that runs depends on the actual object type
        for (Employee e : staff) {
            System.out.println();
            e.displayDetails();
            totalPayroll += e.calculateSalary();
        }

        System.out.println("\n--- Method Overloading ---");
        staff[1].work();
        staff[1].work(8);

        System.out.println("\n--- Summary ---");
        System.out.println("Total employees : " + Employee.getEmployeeCount());
        System.out.printf("Total payroll   : Rs. %.2f%n", totalPayroll);
    }
}
