package Day1;

public class tax {
    static void main() {
        Double income = 1400000.00;
        double tax = 0;
        if (income <= 300000) {
            tax = 0;
        } else if (income <= 700000) {
            tax = (income - 300000) * 0.05;
        } else if (income <= 1200000) {
            tax = 20000 + (income - 500000) * 0.10;
        } else if (income >= 1200000) {
            tax = 70000 + (income - 1200000) * 0.15;
        }
        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double takeHome = income - totalTax;

        System.out.println("Base Tax: " + tax);
        System.out.println("Cess: " + cess);
        System.out.println("Total Tax: " + totalTax);
        System.out.println("Take Home: " + takeHome);
    }
}
