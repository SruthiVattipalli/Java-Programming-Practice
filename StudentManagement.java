import java.util.Scanner;

class Student {
    int id;
    String name;
    double marks;

    void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Marks: " + marks);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.print("Enter Student ID: ");
        s.id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        s.name = sc.nextLine();

        System.out.print("Enter Student Marks: ");
        s.marks = sc.nextDouble();

        System.out.println("\nStudent Details");
        s.displayDetails();

        sc.close();
    }
}
