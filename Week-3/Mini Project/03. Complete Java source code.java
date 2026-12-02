EmployeeManagementSystem.java.
  
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String toFileString() {
        return id + "|" + name + "|" + department + "|" + salary;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

public class EmployeeManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static final String FILE_NAME = "employees.txt";

    // Read integer input safely
    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid integer.");
            }
        }
    }

    // Read salary safely
    static double readSalary(String message) {
        while (true) {
            try {
                System.out.print(message);
                double salary = Double.parseDouble(sc.nextLine());

                if (salary < 0 || !Double.isFinite(salary)) {
                    System.out.println("Salary must be a valid non-negative number.");
                } else {
                    return salary;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid salary! Enter a valid number.");
            }
        }
    }

    // Check whether employee ID already exists
    static boolean employeeExists(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return true;
            }
        }
        return false;
    }

    // Add employee
    static void addEmployee() {
        int id = readInt("Enter Employee ID: ");

        if (id <= 0) {
            System.out.println("Employee ID must be positive.");
            return;
        }

        if (employeeExists(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Department: ");
        String department = sc.nextLine().trim();

        if (name.isEmpty() || department.isEmpty()
                || name.contains("|") || department.contains("|")) {
            System.out.println("Invalid name or department.");
            return;
        }

        double salary = readSalary("Enter Salary: ");

        Employee emp = new Employee(id, name, department, salary);
        employees.add(emp);

        System.out.println("Employee added successfully!");
    }

    // Display all employees
    static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.println("\n--- Employee Records ---");

        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    // Search employee by ID
    static void searchEmployee() {
        int id = readInt("Enter Employee ID to search: ");

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                System.out.println("Employee found:");
                System.out.println(emp);
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    // Save employees to file
    static void saveEmployees() {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Employee emp : employees) {
                writer.write(emp.toFileString());
                writer.newLine();
            }

            System.out.println("Employee data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Load employees from file
    static void loadEmployees() {
        ArrayList<Employee> loadedEmployees = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 4) {
                        throw new IllegalArgumentException();
                    }

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String department = data[2];
                    double salary = Double.parseDouble(data[3]);

                    if (id <= 0 || name.isEmpty() || department.isEmpty()
                            || salary < 0 || !Double.isFinite(salary)) {
                        throw new IllegalArgumentException();
                    }

                    boolean duplicate = false;

                    for (Employee emp : loadedEmployees) {
                        if (emp.getId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Skipped duplicate employee ID: " + id);
                    } else {
                        loadedEmployees.add(
                                new Employee(id, name, department, salary));
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Skipped invalid record: " + line);
                }
            }

            employees.clear();
            employees.addAll(loadedEmployees);

            System.out.println("Employee data loaded successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("File not found. Save employee data first.");
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Save Employees");
            System.out.println("5. Load Employees");
            System.out.println("6. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addEmployee();
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    saveEmployees();
                    break;

                case 5:
                    loadEmployees();
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
