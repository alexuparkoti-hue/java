//Employee Record System: You can enter ID, name, and salary. Then, you can display the list of all employees.

import java.util.Scanner;
import java.util.ArrayList;

public class project {
    private int id;
    private String name;
    private double salary;

    // Constructor to store one employee's data
    public project(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Display single employee
    void display() {
        System.out.println("Employee ID     : " + id);
        System.out.println("Employee Name   : " + name);
        System.out.println("Employee Salary : " + salary);
        System.out.println("------------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<project> employeeList = new ArrayList<>();
        int choice;


        System.out.println(" Welcome to Employee Record System ");


        do {
            System.out.println("\n1. --- Add Employee ---");
            System.out.println("2. --- Display All Employees ---");
            System.out.println("3. --- Exit ---");
            System.out.print("Enter your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the Employee ID     : ");
                    int id = sc.nextInt();
                    System.out.print("Enter the Employee Name   : ");
                    String name = sc.next();
                    System.out.print("Enter the Employee Salary : ");
                    double salary = sc.nextDouble();

                    employeeList.add(new project(id, name, salary));
                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    if (employeeList.isEmpty()) {
                        System.out.println("No employees found. Please add employees first.");
                    } else {
                        System.out.println("\n--- Employee List ---");
                        for (project p : employeeList) {
                            p.display();
                        }
                        System.out.println("Total Employees: " + employeeList.size());
                    }
                    break;

                case 3:
                    System.out.println("Exiting the program.!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1, 2, or 3.");
            }

        } while (choice != 3);

        sc.close();
    }
}