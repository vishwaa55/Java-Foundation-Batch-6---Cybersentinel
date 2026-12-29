package CaseStudyDay16;

class InvalidMarkException extends RuntimeException {
    public InvalidMarkException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ReportSession implements AutoCloseable {
    private final String title;

    public ReportSession(String title) {
        this.title = title;
        System.out.println("Open - " + title);
    }

    public void line(String text) {
        System.out.println(" " + text);
    }

    @Override
    public void close() {
        System.out.println("Close - " + title);
    }
}

public class MarksApp {

    static int parseMark(String text) {
        try {
            return Integer.parseInt(text.trim());
        } 
        catch (NumberFormatException e) {
            throw new InvalidMarkException("mark is not a number: " + text, e);
        }
    }

    public static void main(String[] args) {
        String[] rawMarks = {"88", " 74 ","7O", "60"};

        try (ReportSession report = new ReportSession("Marks report")) {
            for (String raw : rawMarks) {
                int mark = parseMark(raw);
                report.line("mark = " + mark);
            }
        } catch (InvalidMarkException e) {
            System.out.println("Stopped: " + e.getMessage());
            System.out.println("cause: " + e.getCause());
        }
    }
}
