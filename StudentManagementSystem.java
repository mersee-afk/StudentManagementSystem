import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    String course;

    Student(int rollNo, String name, String course) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
    }

    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Course: " + course;
    }
}

public class StudentManagementSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        students.add(new Student(roll, name, course));
        System.out.println("✅ Student Added Successfully!\n");
    }

    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.\n");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
            System.out.println();
        }
    }

    public static void searchStudent() {
        System.out.print("Enter Roll No to Search: ");
        int roll = sc.nextInt();
        boolean found = false;
        for (Student s : students) {
            if (s.rollNo == roll) {
                System.out.println("Found: " + s + "\n");
                found = true;
                break;
            }
        }
        if (!found) System.out.println("❌ Student Not Found!\n");
    }

    public static void deleteStudent() {
        System.out.print("Enter Roll No to Delete: ");
        int roll = sc.nextInt();
        students.removeIf(s -> s.rollNo == roll);
        System.out.println("✅ Student Deleted (if existed).\n");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("----- Student Management System -----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose Option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("❌ Invalid Choice!\n");
            }
        }
    }
}