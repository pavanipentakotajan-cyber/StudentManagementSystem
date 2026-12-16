
package model;

public class Student extends Person {

    private int studentId;
    private String course;
    private double marks;

    public static int totalStudents = 0;

    public Student(int studentId, String name, String course, int age, double marks) {
        super(name, age);
        this.studentId = studentId;
        this.course = course;
        this.marks = marks;
        totalStudents++;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name      : " + getName());
        System.out.println("Course    : " + course);
        System.out.println("Age       : " + getAge());
        System.out.println("Marks     : " + marks);
        System.out.println("----------------------------");
    }
}
