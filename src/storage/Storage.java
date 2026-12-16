
package storage;

import model.Student;
import java.util.ArrayList;

public interface Storage {

    void saveStudents(ArrayList<Student> students);

    ArrayList<Student> loadStudents();
}
