
package service;

import model.Student;
import java.util.ArrayList;
import java.util.HashMap;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private HashMap<Integer, Student> studentMap = new HashMap<>();

    public void addStudent(Student student) {
        if (studentMap.containsKey(student.getStudentId())) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        studentMap.put(student.getStudentId(), student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.displayDetails();
        }
    }

    public void searchStudent(int id) {
        Student student = studentMap.get(id);

        if (student != null) {
            student.displayDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    public void updateStudent(int id, String course, double marks) {
        Student student = studentMap.get(id);

        if (student != null) {
            student.setCourse(course);
            student.setMarks(marks);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public void deleteStudent(int id) {
        Student student = studentMap.remove(id);

        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public ArrayList<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
}
