

public class Main {

    public static void main(String[] args) {

        Policy[] policies = {

            new MotorPolicy("POL1001", "Arun", 500000,
                PolicyStatus.ACTIVE, "Car", 7, 2000),

            new MotorPolicy("POL1002", "Bala", 300000,
                PolicyStatus.DRAFT, "Bike", 2, 150),

            new HealthPolicy("POL1003", "Charan", 800000,
                PolicyStatus.ACTIVE, 50, 3, true),

            new HealthPolicy("POL1004", "David", 500000,
                PolicyStatus.LAPSED, 25, 1, false),

            new TravelPolicy("POL1005", "Ezhil", 200000,
                PolicyStatus.CANCELLED, "Singapore", 20, true),

            new TravelPolicy("POL1006", "Farhan", 100000,
                PolicyStatus.ACTIVE, "Goa", 5, false)

        };


        System.out.println("Policy Premiums:");

        for (Policy p : policies) {
            System.out.println(p.getPolicyNumber() + " : Rs." + p.calculatePremium());
        }


        double[][] monthlyCollection = {
            {10000, 12000, 15000},  // Motor
            {15000, 18000, 20000},  // Health
            {8000, 10000, 12000}    // Travel
        };

        String[] regions = {"Motor", "Health", "Travel"};

        System.out.println("Monthly Collection by Sector:");

        double grandTotal = 0;

        for (int i = 0; i < monthlyCollection.length; i++) {

            double total = 0;

            for (int j = 0; j < monthlyCollection[i].length; j++) {
                total += monthlyCollection[i][j];
            }

            System.out.println(regions[i] + ": Rs." + total);

            grandTotal += total;
        }

        System.out.println("Overall Total: Rs." + grandTotal);


        // Jagged Array 
        double[][] branchCollections = {
            {5000, 7000},
            {8000, 9000, 6000},
            {4000}
        };

        System.out.println("Branch Collections by Sector:");

        double branchGrandTotal = 0;

        for (int i = 0; i < branchCollections.length; i++) {

            double total = 0;

            for (int j = 0; j < branchCollections[i].length; j++) {
                total += branchCollections[i][j];
            }

            System.out.println(regions[i] + ": Rs." + total);

            branchGrandTotal += total;
        }

        System.out.println("Overall Branch Total: Rs." + branchGrandTotal);


        
    }
}
