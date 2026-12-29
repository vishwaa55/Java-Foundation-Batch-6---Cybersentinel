package CaseStudyDay16;
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public class WalletApp {

    static int balance = 500;
    static void withdraw(int amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount can't be negative");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Need " + amount + " but balance is " + balance);
        }
        balance -=amount;
    }

    public static void main(String[] args) {
        String[] requests = {"200", "abc", "900", "100"};

        for (String request : requests) {
            try {
                int amount = Integer.parseInt(request);
                withdraw(amount);
                System.out.println("Withdrew " + amount);
            } 
            catch (NumberFormatException e) {
                System.out.println("Nt a number: " + request);
            } 
            catch (InsufficientFundsException e) {
                System.out.println("Refused: " + e.getMessage());
            } 
            finally {
                System.out.println("Current balance" + balance);
            }
        }

        try {
            withdraw(-5);
        } catch (InsufficientFundsException | IllegalArgumentException e) {
            System.out.println("error: " + e.getMessage());
        }
    }
}
