
package threading;

import model.Student;
import storage.Storage;
import java.util.ArrayList;

public class StudentSaveThread extends Thread {

    private ArrayList<Student> students;
    private Storage storage;

    public StudentSaveThread(ArrayList<Student> students, Storage storage) {
        this.students = students;
        this.storage = storage;
    }

    @Override
    public void run() {
        storage.saveStudents(students);
        System.out.println("Background saving completed!");
    }
}
