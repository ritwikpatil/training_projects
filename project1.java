package projects;

import java.util.ArrayList;
import java.util.Scanner;

abstract class Student {
    private int studentId;
    private String name;
    private double marks;
    private char grade;

    public Student(int studentId, String name, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public double getMarks() { return marks; }
    public char getGrade() { return grade; }

    public void setMarks(double marks) { this.marks = marks; }
    public void setGrade(char grade) { this.grade = grade; }

    public abstract void calculateGrade();

    public void displayDetails() {
        System.out.println("ID: " + studentId + " | Name: " + name + " | Marks: " + marks + " | Grade: " + grade);
    }
}

class RegularStudent extends Student {
    public RegularStudent(int studentId, String name, double marks) {
        super(studentId, name, marks);
    }

    @Override
    public void calculateGrade() {
        double m = getMarks();
        if (m >= 90) setGrade('A');
        else if (m >= 75) setGrade('B');
        else if (m >= 60) setGrade('C');
        else setGrade('F');
    }
}

class ScholarshipStudent extends Student {
    public ScholarshipStudent(int studentId, String name, double marks) {
        super(studentId, name, marks);
    }

    @Override
    public void calculateGrade() {
        double m = getMarks() + 5;
        if (m > 100) m = 100;
        if (m >= 90) setGrade('A');
        else if (m >= 75) setGrade('B');
        else if (m >= 60) setGrade('C');
        else setGrade('F');
    }
}

class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        s.calculateGrade();
        students.add(s);
        System.out.println("Student added successfully!");
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (Student s : students) s.displayDetails();
    }

    public void searchStudentById(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.displayDetails();
                return;
            }
        }
        System.out.println("Student ID not found.");
    }

    public void updateMarks(int id, double newMarks) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setMarks(newMarks);
                s.calculateGrade();
                System.out.println("Marks updated!");
                return;
            }
        }
        System.out.println("Student ID not found.");
    }

    public void findTopper() {
        if (students.isEmpty()) return;
        Student topper = students.get(0);
        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) topper = s;
        }
        System.out.print("Top Performer: ");
        topper.displayDetails();
    }
}

public class project1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student\n2. View Students\n3. Search Student\n4. Update Marks\n5. Find Topper\n6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 6) break;

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    System.out.print("Type (1.Regular / 2.Scholarship): ");
                    int type = sc.nextInt();
                    if (type == 1) service.addStudent(new RegularStudent(id, name, marks));
                    else service.addStudent(new ScholarshipStudent(id, name, marks));
                    break;
                case 2:
                    service.displayAllStudents();
                    break;
                case 3:
                    System.out.print("Enter ID to search: ");
                    service.searchStudentById(sc.nextInt());
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    int uId = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    double uMarks = sc.nextDouble();
                    service.updateMarks(uId, uMarks);
                    break;
                case 5:
                    service.findTopper();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}