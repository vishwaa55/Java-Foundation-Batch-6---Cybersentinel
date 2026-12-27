package AssignmentDay13.Set1;

import java.util.*;

public class Main {


    static String cleanName(String name) {

        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }

        return name.trim().replaceAll("\\s+", " ");
    }

    static String[] splitName(String name) {

        return cleanName(name).split(" ");
    }

    static String maskPhone(String phone) {

        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException(
                "Phone must contain exactly 10 digits"
            );
        }

        return "XXXXXX" + phone.substring(6);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Set<Customer> customers = new HashSet<>();
            System.out.println("Enter number of customer records:");
            int count = Integer.parseInt(sc.nextLine());

            if (count <= 0 || count > 100) {
                throw new IllegalArgumentException("Enter a number between 1 and 100");
            }

            for (int i = 1; i <= count; i++) {

                System.out.println("\nCustomer " + i);

                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter email: ");
                String email = sc.nextLine();

                System.out.print("Enter phone: ");
                String phone = sc.nextLine();

                Customer customer =new Customer(name, email, phone);

                boolean added = customers.add(customer);

                if (!added) {
                    System.out.println("Duplicate customer detected!");
                }
            }

            System.out.println("\nUnique Customers:");

            for (Customer customer : customers) {
                System.out.println(customer);
            }

            System.out.println("Total unique customers: " + customers.size());



            System.out.println("Record Demonstration:");

            CustomerRecord r1 = new CustomerRecord("John", "JOHN@gmail.com", "9876543210");
            CustomerRecord r2 = new CustomerRecord("John", "john@gmail.com", "9876543210");

            System.out.println("Record 1: " + r1);
            System.out.println("Record 2: " + r2);

            System.out.println("Are records equal? " + r1.equals(r2));

            System.out.println("Record hash codes equal? " +
                (r1.hashCode() == r2.hashCode())
            );


            System.out.println("String Operations:");

            String originalName = "  John   Smith  ";

            String cleanedName = cleanName(originalName);

            System.out.println("Original: [" + originalName + "]");
            System.out.println("Cleaned: [" + cleanedName + "]");

            System.out.println("Split name:");

            for (String part : splitName(cleanedName)) {
                System.out.println(part);
            }

            String phone = "9876543210";

            System.out.println("Original phone: " + phone);
            System.out.println("Masked phone: " + maskPhone(phone));


            String original = "hello";
            String modified = original.toUpperCase();

            System.out.println("\nOriginal string: " + original);
            System.out.println("Modified string: " + modified);


            String s1 = "Java";
            String s2 = "Java";
            String s3 = new String("Java");

            System.out.println("String Constant Pool:");

            System.out.println(s1 == s2);
            System.out.println(s1 == s3);
            System.out.println(s1.equals(s3));


            System.out.println("Notification System:");

            Notifier emailNotifier = new EmailNotifier();
            Notifier smsNotifier = new SmsNotifier();

            emailNotifier.showStatus();
            emailNotifier.sendNotification(
                "Customer registration successful"
            );
            smsNotifier.sendNotification(
                "Your account has been created"
            );

            System.out.println("Interface Demonstration:");

            CustomerAction action =customer -> System.out.println("Processing verified customer: " +customer.getName());

            if (!customers.isEmpty()) {
                Customer firstCustomer =
                    customers.iterator().next();

            if (firstCustomer instanceof VerifiedCustomer) {
                    action.perform(firstCustomer);
                }
            }

        } catch (NumberFormatException e) {

            System.out.println("Invalid number entered.");

        } catch (IllegalArgumentException e) {

            System.out.println("Input error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Unexpected error: " + e.getMessage());

        }
    }
}
