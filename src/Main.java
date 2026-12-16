
import model.Student;
import service.StudentManager;
import storage.StudentStorage;
import threading.StudentSaveThread;
import java.util.Scanner;
import java.util.ArrayList;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        StudentStorage storage = new StudentStorage();

        ArrayList<Student> savedStudents = storage.loadStudents();

        for (Student s : savedStudents) {
            manager.addStudent(s);
        }

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save Records");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        if (age <= 0 || marks < 0 || marks > 100) {
                            System.out.println("Invalid age or marks!");
                            break;
                        }

                        manager.addStudent(
                                new Student(id, name, course, age, marks));
                        break;

                    case 2:
                        manager.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        manager.searchStudent(sc.nextInt());
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        double newMarks = sc.nextDouble();

                        if (newMarks < 0 || newMarks > 100) {
                            System.out.println("Invalid marks!");
                            break;
                        }

                        manager.updateStudent(updateId, newCourse, newMarks);
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        manager.deleteStudent(sc.nextInt());
                        break;

                    case 6:
                        StudentSaveThread thread = new StudentSaveThread(
                                manager.getAllStudents(), storage);
                        thread.start();
                        break;

                    case 7:
                        storage.saveStudents(manager.getAllStudents());
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter valid input!");
                sc.nextLine();
                choice = 0;
            }

        } while (choice != 7);

        sc.close();
    }
}
