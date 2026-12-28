package AssignmentDay15.Set2;

public class StudentFee {
    private String studentName;
    private double baseFee;
    private boolean earlyBird;
    private boolean sibling;
    private boolean scholarship;

    public StudentFee(String studentName, double baseFee,
            boolean earlyBird, boolean sibling,boolean scholarship) {

        if (studentName == null || studentName.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }

        if (!Double.isFinite(baseFee) || baseFee <= 0) {
            throw new IllegalArgumentException("Fee must be greater than zero.");
        }

        this.studentName = studentName.strip();
        this.baseFee = baseFee;
        this.earlyBird = earlyBird;
        this.sibling = sibling;
        this.scholarship = scholarship;
    }

    public String getStudentName(){
        return studentName;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public boolean hasEarlyBird() {
        return earlyBird;
    }

    public boolean hasSibling(){
        return sibling;
    }

    public boolean hasScholarship() {
        return scholarship;
    }
    @Override
    public String toString() {
        return studentName + " - Base Fee: Rs." + baseFee;
    }
}
