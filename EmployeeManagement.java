import java.util.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }
}

public class EmployeeManagement {
    static ArrayList<Employee> employees = new ArrayList<>();

    static void addEmployee(Employee e) {
        employees.add(e);
        System.out.println("Employee added successfully!");
    }

    static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee e : employees) {
            e.display();
        }
    }

    static void searchEmployee(int id) {
        for (Employee e : employees) {
            if (e.id == id) {
                e.display();
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    static void deleteEmployee(int id) {
        boolean removed = employees.removeIf(e -> e.id == id);

        if (removed)
            System.out.println("Employee deleted.");
        else
            System.out.println("Employee not found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Employee");
            System.out.println("2.Display Employees");
            System.out.println("3.Search Employee");
            System.out.println("4.Delete Employee");
            System.out.println("5.Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    addEmployee(new Employee(id, name, dept, salary));
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    searchEmployee(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    deleteEmployee(sc.nextInt());
                    break;

                case 5:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
