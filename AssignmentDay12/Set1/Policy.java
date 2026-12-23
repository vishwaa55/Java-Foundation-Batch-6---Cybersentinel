    
enum PolicyStatus {
    DRAFT,
    ACTIVE,
    LAPSED,
    CANCELLED
}

interface PolicyReport {
    void displayPolicyDetails();
}

public abstract class Policy implements PolicyReport {

    private String policyNumber;
    private String policyHolder;
    private double amount;
    private PolicyStatus status;

    public Policy(String policyNumber, String policyHolder,
                  double amount, PolicyStatus status) {

        setPolicyNumber(policyNumber);

        if (policyHolder == null || policyHolder.isBlank()) {
            throw new IllegalArgumentException("Policy holder name cannot be empty or null.");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Coverage amount must be positive.");
        }

        if (status == null) {
            throw new IllegalArgumentException("Policy status can't be null.");
        }

        this.policyHolder = policyHolder.trim();
        this.amount = amount;
        this.status = status;
    }

    public void setPolicyNumber(String policyNumber) {

        if (policyNumber == null ||
                !policyNumber.matches("POL\\d{4}")) {
            throw new IllegalArgumentException("Invalid policy number. It must start with 'POL' followed by 4 digits.");
        }

        this.policyNumber = policyNumber;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getPolicyHolder() {
        return policyHolder;
    }

    public double getAmount() {
        return amount;
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyStatus status) {

        if (status == null) {
            throw new IllegalArgumentException("Status can't be null.");
        }

        this.status = status;
    }

    public abstract double calculatePremium();

    @Override
    public void displayPolicyDetails() {

        System.out.println("Policy Number : " + policyNumber);
        System.out.println("Policy Holder : " + policyHolder);
        System.out.println("Coverage      : " + amount);
        System.out.println("Status        : " + status);
        System.out.println("Premium       : " + calculatePremium());
    }
}
