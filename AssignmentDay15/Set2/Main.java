package AssignmentDay15.Set2;

import java.util.*;
import java.util.function.*;

public class Main {

    public static void main(String[] args) {

        DiscountRule earlyBird = fee -> fee * 0.90;
        DiscountRule sibling = fee -> fee * 0.95;
        DiscountRule scholarship = fee -> Math.max(0, fee - 1000);

        earlyBird.displayRule("Early-bird");
        sibling.displayRule("Sibling");
        scholarship.displayRule("Scholarship");


        Function<Double, Double> earlyBirdFunction =earlyBird::apply;
        Function<Double,Double> siblingFunction =sibling::apply;
        Function<Double, Double> scholarshipFunction =scholarship::apply;
        Function<Double, Double> discountChain =
                earlyBirdFunction.andThen(siblingFunction).andThen(scholarshipFunction);

        double baseFee = 20000;
        double finalFee = discountChain.apply(baseFee);

        System.out.println("\nDiscount Calculation:");
        System.out.println("Base Fee: Rs." + baseFee);
        System.out.println("After Early-bird: Rs." +earlyBirdFunction.apply(baseFee));
        System.out.println("After All Discounts: Rs." + finalFee);

        Function<Double, Double> addTax =  fee -> fee * 1.18;
        Function<Double, Double> discountThenTax =addTax.compose(discountChain);
        System.out.println("After Discounts + 18% Tax: Rs." + discountThenTax.apply(baseFee));
        Function<Double, Double> reverseChain =
                scholarshipFunction
                        .andThen(siblingFunction)
                        .andThen(earlyBirdFunction);

        System.out.println("Reverse Discount Order: Rs." +reverseChain.apply(baseFee));

        List<StudentFee> students = new ArrayList<>();

        students.add(new StudentFee(
                "Asha", 20000, true, true, true));

        students.add(new StudentFee(
                "Rahul", 15000, true, false, false));

        students.add(new StudentFee(
                "Priya", 25000, false, true, true));

        System.out.println("\nRefactored Fee Processing:");
        students.stream()
                .filter(student -> student.hasEarlyBird())
                .forEach(student ->System.out.println(student.getStudentName()));

        students.forEach(student -> {
            double fee = calculateStudentFee(student);
            System.out.println(student.getStudentName() +" -> Rs." + fee);
        });

        System.out.println("\nMethod References:");
        Predicate<Double> validFee = FeeUtils::validateAmount;
        System.out.println("Valid fee? " + validFee.test(20000.0));

        FeeCalculator calculator = new FeeCalculator();
        Function<Double, String> formatter =calculator::format;
        System.out.println(formatter.apply(16100.0));

        Function<String, String> cleanName =String::trim;
        System.out.println("Cleaned name: " +cleanName.apply("  Asha  "));

        BiFunction<String, Double, StudentFee> studentCreator =
                (name, fee) -> new StudentFee(name, fee, false, false, false);

        StudentFee newStudent =studentCreator.apply("Karthik", 18000.0);
        System.out.println("Created: " + newStudent);

        System.out.println("\nOptional Demonstration:");

        Optional<StudentFee> result =findStudent(students, "Asha");
        double fee = result.map(Main::calculateStudentFee).orElse(0.0);
        System.out.println("Asha's calculated fee: Rs." + fee);

        result.ifPresent(student ->
                System.out.println("Found student: " +student.getStudentName()));

        Optional<StudentFee> missing =findStudent(students, "Arun");

        System.out.println("Missing student fee: " +
                missing.map(Main::calculateStudentFee).orElse(0.0));
    }


    public static double calculateStudentFee(StudentFee student) {
        Function<Double, Double> feeCalculation =Function.identity();

        if (student.hasEarlyBird()) {
            feeCalculation = feeCalculation.andThen(fee -> fee * 0.90);
        }
        if (student.hasSibling()) {
            feeCalculation = feeCalculation.andThen(fee -> fee * 0.95);
        }

        if (student.hasScholarship()) {
            feeCalculation = feeCalculation.andThen( fee -> Math.max(0, fee - 1000));
        }
        return feeCalculation.apply(student.getBaseFee());
    }


    public static Optional<StudentFee> findStudent(
            List<StudentFee> students, String name) {

        return students.stream()
                .filter(student ->student.getStudentName().equalsIgnoreCase(name))
                .findFirst();
    }
}

class FeeUtils {
    public static boolean validateAmount(double fee) {
        return Double.isFinite(fee) && fee > 0;
    }
}
class FeeCalculator {
    public String format(double fee) {
    return String.format("Formatted Fee: Rs.%.2f", fee);
    }
}

