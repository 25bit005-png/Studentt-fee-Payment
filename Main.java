import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FeeSystem system = new FeeSystem();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Pay Fee");
            System.out.println("3. View Student");
            System.out.println("4. Generate Receipt");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Total Fee: ");
                    double fee = sc.nextDouble();

                    system.addStudent(new Student(id, name, fee));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    system.payFee(sid, amount);
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    system.showStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int rid = sc.nextInt();
                    System.out.print("Enter Amount Paid: ");
                    double paid = sc.nextDouble();

                    system.generateReceipt(rid, paid);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}