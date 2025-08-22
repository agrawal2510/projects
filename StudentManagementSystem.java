import java.util.*;

class Student {
    int roll;
    String name, grade;

    Student(int roll, String name, String grade) {
        this.roll = roll;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return roll + " - " + name + " - " + grade;
    }
}

public class StudentManagementSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();
        students.add(new Student(roll, name, grade));
        System.out.println(" Student Added!");
    }

    public static void displayStudents() {
        if (students.isEmpty()) System.out.println("No students found!");
        else students.forEach(System.out::println);
    }

    public static void searchStudent() {
        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();
        for (Student s : students) {
            if (s.roll == roll) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println(" Student not found!");
    }

    public static void removeStudent() {
        System.out.print("Enter Roll No to remove: ");
        int roll = sc.nextInt();
        students.removeIf(s -> s.roll == roll);
        System.out.println(" Student Removed (if existed)");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add  2. Display  3. Search  4. Remove  5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayStudents();
                case 3 -> searchStudent();
                case 4 -> removeStudent();
                case 5 -> { System.out.println(" Bye!"); return; }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }
}
