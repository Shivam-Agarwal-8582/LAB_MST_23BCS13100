import java.util.*;

class EmptyListException extends Exception {
    public EmptyListException(String msg) {
        super(msg);
    }
}

public class StudentList {
    private ArrayList<String> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Enter student name to add: ");
        String name = sc.nextLine();
        students.add(name);
    }

    public void removeStudent() {
        System.out.print("Enter student name to remove: ");
        String name = sc.nextLine();
        students.remove(name);
    }

    public void displayStudents() throws EmptyListException {
        if (students.isEmpty()) throw new EmptyListException("Student list is empty!");
        Collections.sort(students);
        System.out.println("Sorted names: " + students);
    }

    public static void main(String[] args) {
        StudentList sl = new StudentList();
        try {
            sl.addStudent();
            sl.addStudent();
            sl.addStudent();
            sl.displayStudents();
            sl.removeStudent();
            sl.displayStudents();
        } catch (EmptyListException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
