import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        for (Student s : students) {

            System.out.println(
                "ID: " + s.id +
                " | Name: " + s.name +
                " | Course: " + s.course
            );
        }
    }
}