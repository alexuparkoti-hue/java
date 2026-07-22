import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeManager {

    // Employee class to hold employee data
    static class Employee {
        private int id;
        private String name;
        private double salary;

        public Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public int getId()       { return id; }
        public String getName()  { return name; }
        public double getSalary(){ return salary; }

        @Override
        public String toString() {
            return String.format("| %-6d | %-20s | $%,12.2f |", id, name, salary);
        }
    }

    // List to store all employees
    private static List<Employee> employees = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       EMPLOYEE MANAGEMENT SYSTEM       ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> displayAllEmployees();
                case 3 -> {
                    System.out.println("\nGoodbye!");
                    running = false;
                }
                default -> System.out.println("\n[!] Invalid choice. Please enter 1, 2, or 3.\n");
            }
        }

        scanner.close();
    }

    // Print the main menu
    private static void printMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("  1. Add Employee");
        System.out.println("  2. Display All Employees");
        System.out.println("  3. Exit");
        System.out.println("----------------------------------------");
    }

    // Add a new employee
    private static void addEmployee() {
        System.out.println("\n--- ADD NEW EMPLOYEE ---");

        int id = getIntInput("Enter Employee ID   : ");

        // Check for duplicate ID
        for (Employee e : employees) {
            if (e.getId() == id) {
                System.out.println("[!] An employee with ID " + id + " already exists.\n");
                return;
            }
        }

        System.out.print("Enter Employee Name  : ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("[!] Name cannot be empty.\n");
            return;
        }

        double salary = getDoubleInput("Enter Employee Salary: $");

        employees.add(new Employee(id, name, salary));
        System.out.println("\n[✓] Employee \"" + name + "\" added successfully!");
    }

    // Display all employees in a formatted table
    private static void displayAllEmployees() {
        System.out.println("\n--- EMPLOYEE LIST ---");

        if (employees.isEmpty()) {
            System.out.println("No employees found. Please add employees first.\n");
            return;
        }

        String border = "+--------+----------------------+----------------+";
        System.out.println(border);
        System.out.printf("| %-6s | %-20s | %-14s |%n", "ID", "Name", "Salary");
        System.out.println(border);

        for (Employee e : employees) {
            System.out.println(e);
        }

        System.out.println(border);
        System.out.println("Total Employees: " + employees.size());
    }

    // Helper: safely read an integer from user
    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Invalid input. Please enter a whole number.");
            }
        }
    }

    // Helper: safely read a double from user
    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                double value = Double.parseDouble(line.trim());
                if (value < 0) {
                    System.out.println("[!] Salary cannot be negative.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Invalid input. Please enter a valid number.");
            }
        }
    }
}
    
}
