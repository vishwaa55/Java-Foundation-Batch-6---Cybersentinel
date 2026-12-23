public class MotorPolicy extends Policy {

    private String vehicleType;
    private int vehicleAge;
    private int engineCapacity;

    public MotorPolicy(String policyNumber, String policyHolder,
                       double amount, PolicyStatus status,
                       String vehicleType, int vehicleAge,
                       int engineCapacity) {

        super(policyNumber, policyHolder, amount, status);

        if (vehicleType == null ||
                !(vehicleType.equalsIgnoreCase("Car") ||
                  vehicleType.equalsIgnoreCase("Bike"))) {
            throw new IllegalArgumentException(
                "Vehicle type must be Car or Bike."
            );
        }

        if (vehicleAge < 0) {
            throw new IllegalArgumentException(
                "Vehicle age cannot be negative."
            );
        }

        if (engineCapacity <= 0) {
        throw new IllegalArgumentException(
            "Engine capacity must be positive."
    );
        }

        this.vehicleType = vehicleType.trim();
        this.vehicleAge = vehicleAge;
        this.engineCapacity = engineCapacity;
    }

    @Override
    public double calculatePremium() {

        double premium = getAmount() * 0.03;

        if (vehicleAge > 5) {
            premium += premium * 0.10;
        }

        if (engineCapacity > 1500) {
            premium += premium * 0.15;
        }
        else{
            premium += premium * 0.05;
        }

        return premium;
    }

    @Override
    public void displayPolicyDetails() {

        super.displayPolicyDetails();

        System.out.println("Vehicle Type  : " + vehicleType);
        System.out.println("Vehicle Age   : " + vehicleAge);
        System.out.println("Engine CC     : " + engineCapacity);
    }
}
