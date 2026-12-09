import java.util.*;

class StudentRecord {
    int id;
    String name;
    double marks;

    StudentRecord(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + marks);
    }
}

public class StudentResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<StudentRecord> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            students.add(new StudentRecord(id, name, marks));
        }

        students.sort(
            Comparator.comparingDouble((StudentRecord s) -> s.marks)
                      .reversed()
        );

        System.out.println("\n--- Student Results ---");

        for (StudentRecord s : students) {
            s.display();
        }

        if (!students.isEmpty()) {
            StudentRecord topper = students.get(0);

            System.out.println("\nTopper: " + topper.name);
            System.out.println("Highest Marks: " + topper.marks);
        }

        double total = 0;

        for (StudentRecord s : students) {
            total += s.marks;
        }

        if (!students.isEmpty()) {
            System.out.println("Class Average: " +
                total / students.size());
        }

        sc.close();
    }
}
