

public class TravelPolicy extends Policy {

    private String destination;
    private int travelDays;
    private boolean international;

    public TravelPolicy(String policyNumber, String policyHolder,
                        double amount, PolicyStatus status,
                        String destination, int travelDays,
                        boolean international) {

        super(policyNumber, policyHolder, amount, status);

        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException(
                "Destination cannot be empty."
            );
        }

        if (travelDays <= 0) {
            throw new IllegalArgumentException(
                "Travel days must be positive."
            );
        }

        this.destination = destination.trim();
        this.travelDays = travelDays;
        this.international = international;
    }


    @Override
    public double calculatePremium() {

        double dailyRate = 200;

        if (international) {
            dailyRate *= 2;
        }

        double premium = dailyRate * travelDays;

        if (travelDays > 15) {
            premium += premium * 0.15;
        }

        return premium;
    }

    @Override
    public void displayPolicyDetails() {

        super.displayPolicyDetails();

        System.out.println("Destination    : " + destination);
        System.out.println("Travel Days    : " + travelDays);
        System.out.println("International  : " + international);
    }
}

