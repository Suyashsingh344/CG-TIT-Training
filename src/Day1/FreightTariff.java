package Day1;


public class FreightTariff {
    public static void main(String[] args) {

        char zone = 'E';
        double weight = 60;
        boolean hazardous = true;
        boolean priority = true;

        double rate = 0;

        // Step 1: Find zone rate
        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone");
                return;
        }

        // Step 2: Calculate base charge
        double base = weight * rate;

        // Step 3: Calculate heavy fee
        double heavyFee = 0;

        if (weight > 50) {
            heavyFee = base * 0.10;
        }

        // Step 4: Hazardous fee
        double hazardFee = 0;

        if (hazardous) {
            hazardFee = 500;
        }

        // Step 5: Calculate total
        double total = base + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        // Step 6: Display output
        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}

