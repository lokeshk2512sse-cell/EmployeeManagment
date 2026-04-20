import java.util.*;

// Custom Exception
class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String msg) {
        super(msg);
    }
}

// Employee Class
class Employee {
    private int id;
    private String name;
    private double salary;
    private String department;
    private String email;
    private String phone;

    public Employee(int id, String name, double salary, String department, String email, String phone) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.email = email;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void update(String name, double salary, String department, String email, String phone) {
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.email = email;
        this.phone = phone;
    }

    public void display() {
        System.out.println("\n--- Employee Details ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("------------------------");
    }
}

// Management Class
class EmployeeManagement {
    private ArrayList<Employee> employees = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Employee
    public void addEmployee() {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            employees.add(new Employee(id, name, salary, dept, email, phone));
            System.out.println("✅ Employee added successfully!");

        } catch (Exception e) {
            System.out.println("❌ Invalid input!");
            sc.nextLine();
        }
    }

    // View Employees
    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee e : employees) {
            e.display();
        }
    }

    // Find Employee
    public Employee findEmployee(int id) throws EmployeeNotFoundException {
        for (Employee e : employees) {
            if (e.getId() == id) return e;
        }
        throw new EmployeeNotFoundException("Employee not found!");
    }

    // Update Employee
    public void updateEmployee() {
        try {
            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            Employee e = findEmployee(id);

            System.out.print("New Name: ");
            String name = sc.nextLine();

            System.out.print("New Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("New Department: ");
            String dept = sc.nextLine();

            System.out.print("New Email: ");
            String email = sc.nextLine();

            System.out.print("New Phone: ");
            String phone = sc.nextLine();

            e.update(name, salary, dept, email, phone);
            System.out.println("✅ Employee updated successfully!");

        } catch (EmployeeNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Invalid input!");
            sc.nextLine();
        }
    }

    // Delete Employee
    public void deleteEmployee() {
        try {
            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            Employee e = findEmployee(id);
            employees.remove(e);

            System.out.println("✅ Employee deleted successfully!");

        } catch (EmployeeNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Invalid input!");
            sc.nextLine();
        }
    }

    // Menu
    public void start() {
        int choice;

        do {
            System.out.println("\n====== EMPLOYEE MANAGEMENT ======");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3:
                    try {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        findEmployee(id).display();
                    } catch (EmployeeNotFoundException e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                    break;
                case 4: updateEmployee(); break;
                case 5: deleteEmployee(); break;
                case 6: System.out.println("👋 Thank you!"); break;
                default: System.out.println("❌ Invalid choice!");
            }

        } while (choice != 6);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        EmployeeManagement system = new EmployeeManagement();
        system.start();
    }
}