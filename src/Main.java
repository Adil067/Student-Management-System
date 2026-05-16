import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Roll Number: ");
                    String roll = scanner.nextLine();
                    System.out.print("Enter Marks (out of 100): ");
                    double marks = scanner.nextDouble();
                    dao.addStudent(new Student(name, roll, marks));
                    break;

                case 2:
                    List<Student> students = dao.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\nID  | Name              | Roll No  | Marks | Grade");
                        System.out.println("----------------------------------------------------");
                        for (Student s : students) {
                            System.out.printf("%-4d| %-18s| %-9s| %-6.1f| %s%n",
                                    s.getId(), s.getName(), s.getRollNumber(), s.getMarks(), s.getGrade());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    String searchRoll = scanner.nextLine();
                    Student found = dao.searchByRoll(searchRoll);
                    if (found != null) {
                        System.out.println("\nFound: " + found.getName() +
                                " | Roll: " + found.getRollNumber() +
                                " | Marks: " + found.getMarks() +
                                " | Grade: " + found.getGrade());
                    } else {
                        System.out.println("❌ Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll Number to update: ");
                    String updateRoll = scanner.nextLine();
                    System.out.print("Enter new Marks: ");
                    double newMarks = scanner.nextDouble();
                    dao.updateMarks(updateRoll, newMarks);
                    break;

                case 5:
                    System.out.print("Enter Roll Number to delete: ");
                    String deleteRoll = scanner.nextLine();
                    dao.deleteStudent(deleteRoll);
                    break;

                case 6:
                    System.out.println("Goodbye! 👋");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}