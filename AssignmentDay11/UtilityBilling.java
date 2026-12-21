import java.util.*;
public class UtilityBilling {
        public static double calculateBill(int units, String category, boolean late, boolean online) {
            double ratePerUnit;
            switch (category.toLowerCase()) {
                case "domestic":
                    ratePerUnit = 5.0;
                    break;
                case "commercial":
                    ratePerUnit = 8.0;
                    break;
                case "industrial":
                    ratePerUnit = 10.0;
                    break;
                default:
                    System.out.println("Invalid consumer category.");
                    return -1;
            }

            double billAmount = units * ratePerUnit;
            //Operator Precedence
            if (late) { 
                billAmount += billAmount * 0.05;//Extra fee
            }

            if (online) {
                billAmount -= billAmount * 0.02;//Discount
            }

            return billAmount;
        }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        String category;
        int units;
        boolean late;
        boolean online;
        double billAmount;

        while(true){
        System.out.println("ELECTRICITY BILLING SYSTEM");
        System.out.println("1. Calculate Bill");
        System.out.println("2. Exit");

        System.out.println("Enter your choice:");
        int ch = sc.nextInt();
        sc.nextLine();
        switch (ch) {
            case 1:
                System.out.println("Enter customer name:");
                name = sc.nextLine();

                System.out.println("Enter consumer category (domestic/commercial/industrial):");
                category = sc.nextLine();

                System.out.println("Enter units consumed:");
                units = sc.nextInt();

                System.out.println("Late payment? (true/false):");
                late = sc.nextBoolean();

                System.out.println("Online payment? (true/false):");
                online = sc.nextBoolean();
                sc.nextLine();

                billAmount = calculateBill(units, category, late, online);
                System.out.printf("Customer Name: %s\nUnits Consumed: %d\nTotal Bill Amount: %.2f\n", name, units, billAmount);
                System.out.println("Bill for past 12 months:");
                System.out.println("12 MONTH ELECTRICITY STATEMENT");
                //Sample 12 mmonths
                for (int i = 1; i <= 12; i++) {
                    System.out.println("Month " + i + " : Rs." + billAmount);
                }

                break;
            case 2:
                System.out.println("Exiting the program.");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }
    }
}

}

