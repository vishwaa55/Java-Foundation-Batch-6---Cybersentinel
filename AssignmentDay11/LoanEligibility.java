import java.util.*;
public class LoanEligibility {

            public static boolean checkAge(int age) {
            return age >= 21 && age <= 60;
        }

        public static boolean checkIncomeRatio(double income, double emi) {
            return income >= emi * 3;
        }

        public static boolean checkCreditScore(int creditScore) {
            return creditScore >= 650;
        }
        public static boolean checkEmploymentStatus(String employment) {
            return employment.equalsIgnoreCase("employed") || employment.equalsIgnoreCase("self-employed");
        }
        public static boolean checkExistingLoans(int existingLoans) {
            return existingLoans < 3;
        }
        public static String getLoanDetails(int creditScore) {
            if (creditScore >= 750) {
                return "Premium Loan - 8.5%";
            }
            else if (creditScore >= 700) {
                return "Standard Loan - 10%";
            }
            else if (creditScore >= 650) {
                return "Basic Loan - 12%";
            }
            else {
                return "Not Eligible";
            }
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("LOAN ELIGIBILITY CHECKER");
        
        String name;
        int age;
        double income;
        double emi;
        int creditScore;
        String employment;
        int existingLoans;
        int dailyApprovalLimit = 5; 
        int approved = 0;
        
        while(true){
        System.out.println("Enter your choice:\n1. Check Eligibility\n2. Exit");
        int ch = sc.nextInt();
        sc.nextLine(); 
        switch(ch){
            case 1:
                System.out.println("Enter your name:");
                name = sc.nextLine();
                System.out.println("Enter your age:");
                age = sc.nextInt();
                System.out.println("Enter your income:");
                income = sc.nextDouble();
                System.out.println("Enter your EMI:");
                emi = sc.nextDouble();
                System.out.println("Enter your credit score:");
                creditScore = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter your employment status (employed/self-employed/unemployed):");
                employment = sc.nextLine();
                System.out.println("Enter the number of existing loans you have:");
                existingLoans = sc.nextInt();
                sc.nextLine();
                if (age < 0) {
                    System.out.println("Invalid age!");
                    break;
                } 
                else if (income <= 0) {
                    System.out.println("Invalid income!");
                    break;
                }
                else if (emi < 0) {
                    System.out.println("Invalid EMI!");
                    break;
                }
                else if (creditScore < 300 || creditScore > 850) {
                    System.out.println("Invalid credit score!");
                    break;
                }
                else if (existingLoans < 0) {
                    System.out.println("Invalid number of existing loans!");
                    break;
                }
                else {
                    if(checkAge(age) && checkIncomeRatio(income,emi)){ 
                        if(checkCreditScore(creditScore) && checkEmploymentStatus(employment)){
                            if(checkExistingLoans(existingLoans) && dailyApprovalLimit > approved){
                                System.out.println("Congratulations " + name + ", you are eligible for the loan.");
                                approved++;
                                System.out.println("Your loan details are as follows:\n " + getLoanDetails(creditScore));
                            } else {
                                System.out.println("Sorry " + name + ", you are not eligible for the loan.");
                            }
                    }
                    }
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
