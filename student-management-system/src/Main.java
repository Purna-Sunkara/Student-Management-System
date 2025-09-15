import java.util.List;
import java.util.Scanner;
import dao.StudentDao;
import model.Student;

public class Main {
    private static StudentDao studentDao = new StudentDao();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("   Student Management System");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    viewStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Student Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. View Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter course: ");
        String course = scanner.nextLine();

        Student student = new Student(name, email, course);
        if (studentDao.addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentDao.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static void viewStudentById() {
        System.out.println("\n--- View Student by ID ---");
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Student student = studentDao.getStudentById(id);
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student not found with ID: " + id);
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        System.out.print("Enter student ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Student existingStudent = studentDao.getStudentById(id);
        if (existingStudent == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }

        System.out.println("Current details: " + existingStudent);
        System.out.print("Enter new name (current: " + existingStudent.getName() + "): ");
        String name = scanner.nextLine();
        System.out.print("Enter new email (current: " + existingStudent.getEmail() + "): ");
        String email = scanner.nextLine();
        System.out.print("Enter new course (current: " + existingStudent.getCourse() + "): ");
        String course = scanner.nextLine();

        // Use current values if new input is empty
        if (name.trim().isEmpty())
            name = existingStudent.getName();
        if (email.trim().isEmpty())
            email = existingStudent.getEmail();
        if (course.trim().isEmpty())
            course = existingStudent.getCourse();

        Student updatedStudent = new Student(id, name, email, course);
        if (studentDao.updateStudent(updatedStudent)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        System.out.print("Enter student ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Student student = studentDao.getStudentById(id);
        if (student == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }

        System.out.println("Student to delete: " + student);
        System.out.print("Are you sure? (y/n): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            if (studentDao.deleteStudent(id)) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Failed to delete student.");
            }
        } else {
            System.out.println("Delete operation cancelled.");
        }
    }
}