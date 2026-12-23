public class HealthPolicy extends Policy {

    private int age;
    private int numberOfMembers;
    private boolean preExistingCondition;

    public HealthPolicy(String policyNumber, String policyHolder,
                        double amount, PolicyStatus status,
                        int age, int numberOfMembers,
                        boolean preExistingCondition) {

        super(policyNumber, policyHolder, amount, status);

        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException("Invalid age.");
        }

        if (numberOfMembers <= 0) {
            throw new IllegalArgumentException(
                "Number of members must be positive."
            );
        }

        this.age = age;
        this.numberOfMembers = numberOfMembers;
        this.preExistingCondition = preExistingCondition;
    }


    @Override
    public double calculatePremium() {

        double premium = getAmount() * 0.02;

        if (age > 45) {
            premium += premium * 0.20;
        }
        else{
            premium += premium * 0.10;
        }

        if (numberOfMembers > 1) {
            premium += premium * (0.10 * numberOfMembers);
        }

        if (preExistingCondition) {
            premium += premium * 0.25;
        }

        return premium;
    }

    @Override
    public void displayPolicyDetails() {

        super.displayPolicyDetails();

        System.out.println("Age                  : " + age);
        System.out.println("Number of Members    : " + numberOfMembers);
        System.out.println("Pre-existing Disease : " + preExistingCondition);
    }
}
