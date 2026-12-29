package Set1;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class PaymentFileIngestion {
    static class PaymentException extends Exception {
        PaymentException(String message) { super(message); }
        PaymentException(String message, Throwable cause){ super(message, cause); }
    }

    static class ValidationException extends PaymentException {
        ValidationException(String message){ super(message); }
        ValidationException(String message, Throwable cause) { super(message, cause); }
    }
    static class ReconciliationException extends PaymentException {
        ReconciliationException(String message) { super(message); }
    }

    static class InvalidAmountException extends ValidationException {
        InvalidAmountException(String message, Throwable cause){ super(message, cause); }
    }

    record Payment(String id, String mode, double amount) {}
    record Failure(String type, String row, String message) {}

    static class AuditWriter implements AutoCloseable {
        private final BufferedWriter writer;

        AuditWriter(String file) throws IOException {
            writer = Files.newBufferedWriter(Path.of(file));
        }

        void write(String text) throws IOException {
            writer.write(text);
            writer.newLine();
        }

        public void close() throws IOException {
            writer.write("Audit writer closed");
            writer.newLine();
            writer.close();
            System.out.println("AuditWriter closed");
        }
    }

    static Payment parse(String line) throws PaymentException {
        String[] parts = line.split(",", -1);
        if (parts.length != 3) throw new ValidationException("Expected 3 columns");

        double amount;
        try {
        amount = Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            throw new InvalidAmountException("Invalid amount: " + parts[2], e);
        }

        if (amount <= 0) throw new InvalidAmountException("Amount must be positive", new IllegalArgumentException(parts[2]));
            return new Payment(parts[0].trim(), parts[1].trim().toUpperCase(), amount);
    }

    public static void main(String[] args) throws Exception {
        String input = args.length > 0 ? args[0] : "payments.csv";
        List<Payment> valid = new ArrayList<>();
        List<Failure> failures = new ArrayList<>();
        Set<String> ids = new HashSet<>();

        try (BufferedReader reader = Files.newBufferedReader(Path.of(input));
             AuditWriter audit = new AuditWriter("payment_audit.txt")) {
            String line;
            int row = 0;
            while ((line = reader.readLine()) != null) {
                row++;
                if (row == 1 && line.toLowerCase().startsWith("id,")) continue;
                try {
                    Payment payment = parse(line);
                    if (!ids.add(payment.id())) throw new ReconciliationException("Duplicate payment ID: " + payment.id());
                    valid.add(payment);
                    audit.write("ACCEPTED," + payment.id());
                } 
                catch (InvalidAmountException e) {
                    failures.add(new Failure("InvalidAmountException", line, e.getMessage()));
                    audit.write("REJECTED," + line + "," + e.getMessage());
                } 
                catch (ValidationException e) {
                    failures.add(new Failure("ValidationException", line, e.getMessage()));
                    audit.write("REJECTED," + line + "," + e.getMessage());
                } 
                catch (ReconciliationException e) {
                    failures.add(new Failure("ReconciliationException", line, e.getMessage()));
                    audit.write("REJECTED," + line + "," + e.getMessage());
                } 
                catch (PaymentException e) {
                    failures.add(new Failure("PaymentException", line, e.getMessage()));
                    audit.write("REJECTED," + line + "," + e.getMessage());
                }
            }
        }

        Map<String, Long> failureCounts = failures.stream()
                .collect(Collectors.groupingBy(Failure::type, TreeMap::new, Collectors.counting()));

        Map<String, Double> totals = valid.stream()
                .collect(Collectors.groupingBy(Payment::mode, TreeMap::new,
                        Collectors.summingDouble(Payment::amount)));

        try (BufferedWriter report = Files.newBufferedWriter(Path.of("payment_error_report.txt"))) {
            report.write("Rows accepted: " + valid.size());
            report.newLine();
            report.write("Rows rejected: " + failures.size());
            report.newLine();
            report.write("Failures by type: " + failureCounts);
            report.newLine();
            report.write("Amount totals by payment mode: " + totals);
            report.newLine();
            report.write("Rejected rows:");
            report.newLine();
            for (Failure failure : failures) {
                report.write(failure.type() + " | " + failure.row() + " | " + failure.message());
                report.newLine();
            }
        }

        System.out.println("Accepted: " + valid.size());
        System.out.println("Rejected: " + failures.size());
        System.out.println("Failures: " + failureCounts);
        System.out.println("Totals by mode: " + totals);
        System.out.println("Close order: AuditWriter, then BufferedReader");
    }
}
