import java.util.*;

class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String msg) {
        super(msg);
    }
}

public class EmployeeMap {
    private HashMap<Integer, String> employees = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        employees.put(id, name);
    }

    public void getEmployee(int id) throws EmployeeNotFoundException {
        if (!employees.containsKey(id)) throw new EmployeeNotFoundException("Employee ID not found!");
        System.out.println("Name for ID " + id + ": " + employees.get(id));
    }

    public void displayEmployees() {
        System.out.println("Employee Map: " + employees);
    }

    public static void main(String[] args) {
        EmployeeMap em = new EmployeeMap();
        try {
            em.addEmployee();
            em.addEmployee();
            em.addEmployee();
            em.displayEmployees();
            em.getEmployee(102);
            em.getEmployee(999);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
