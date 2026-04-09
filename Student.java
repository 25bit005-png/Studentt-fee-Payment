public class Student {
    int id;
    String name;
    double totalFee;
    double paidFee;

    public Student(int id, String name, double totalFee) {
        this.id = id;
        this.name = name;
        this.totalFee = totalFee;
        this.paidFee = 0;
    }

    public void payFee(double amount) {
        paidFee += amount;
    }

    public double getBalance() {
        return totalFee - paidFee;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Fee: " + totalFee);
        System.out.println("Paid Fee: " + paidFee);
        System.out.println("Balance: " + getBalance());
    }
}