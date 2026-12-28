package AssignmentDay15.Set2;

@FunctionalInterface
public interface DiscountRule {
    double apply(double fee);
    default void displayRule(String ruleName) {
        System.out.println(ruleName + " discount configured.");
    }
}
