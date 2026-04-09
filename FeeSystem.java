import java.util.ArrayList;

public class FeeSystem {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public Student findStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    public void payFee(int id, double amount) {
        Student s = findStudent(id);
        if (s != null) {
            s.payFee(amount);
            System.out.println("Payment successful!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public void showStudent(int id) {
        Student s = findStudent(id);
        if (s != null) {
            s.display();
        } else {
            System.out.println("Student not found!");
        }
    }

    public void generateReceipt(int id, double amount) {
        Student s = findStudent(id);
        if (s != null) {
            System.out.println("\n===== RECEIPT =====");
            System.out.println("Student ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Amount Paid: " + amount);
            System.out.println("Total Paid: " + s.paidFee);
            System.out.println("Balance: " + s.getBalance());
            System.out.println("===================");
        } else {
            System.out.println("Student not found!");
        }
    }
}