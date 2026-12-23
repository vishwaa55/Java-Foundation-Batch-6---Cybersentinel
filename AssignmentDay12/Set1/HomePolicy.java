

public class HomePolicy extends Policy {

    private String propertyType;
    private int propertyAge;
    private String location;

    public HomePolicy(String policyNumber, String policyHolder,
                      double amount, PolicyStatus status,
                      String propertyType, int propertyAge,
                      String location) {

        super(policyNumber, policyHolder, amount, status);

        if (propertyType == null ||
                !(propertyType.equalsIgnoreCase("Apartment") ||
                  propertyType.equalsIgnoreCase("Independent House"))) {
            throw new IllegalArgumentException(
                "Property type must be Apartment or Independent House."
        );
        }

        if (propertyAge < 0) {
            throw new IllegalArgumentException(
                "Property age cannot be negative."
            );
        }

        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException(
                "Location cannot be empty."
            );
        }

        this.propertyType = propertyType.trim();
        this.propertyAge = propertyAge;
        this.location = location.trim();
    }

    @Override
    public double calculatePremium() {

        double premium = getAmount() * 0.01;

        if (propertyAge > 20) {
            premium += premium * 0.20;
        }

        if (propertyType.equalsIgnoreCase("Independent House")) {
            premium += premium * 0.10;
        }

        return premium;
    }

    @Override
    public void displayPolicyDetails() {

        super.displayPolicyDetails();

        System.out.println("Property Type : " + propertyType);
        System.out.println("Property Age  : " + propertyAge);
        System.out.println("Location      : " + location);

        // Open/Closed Principle:
        // HomePolicy extends Policy without modifying existing policy classes.
        // New policy types can be added through inheritance and their own premium calculation.
}
}

