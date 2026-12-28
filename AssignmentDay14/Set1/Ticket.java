package AssignmentDay14.Set1;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Objects;
public class Ticket {
    private int ticketNumber;
    private String user;
    private String summary;
    private String category;
    private int priority;
    private LocalDateTime creationTime;
    private boolean resolved;

    public Ticket(
            int ticketNumber,
            String user,
            String summary,
            String category,
            int priority,
            LocalDateTime creationTime,
            boolean resolved
    ) {

        if (ticketNumber <= 0) {
            throw new IllegalArgumentException("Invalid number");
        }

        if (user == null || user.isBlank()) {
            throw new IllegalArgumentException("User cannot be empty");
        }

        if (summary == null || summary.isBlank()) {
        throw new IllegalArgumentException("Summary cannot be empty");
        }

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        if (priority < 1 || priority > 5) {
         throw new IllegalArgumentException("Priority must be between 1 and 5");
        }

        if (creationTime == null) {
            throw new IllegalArgumentException("Creation time cannot be null");
        }

        this.ticketNumber = ticketNumber;
        this.user = user.strip();
        this.summary = summary.strip();
        this.category = category.strip();
        this.priority = priority;
        this.creationTime = creationTime;
        this.resolved = resolved;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    public String getUser() {
        return user;
    }

    public String getSummary() {
        return summary;
    }

    public String getCategory() {
        return category;
    }

    public int getPriority() {
        return priority;
    }

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    public boolean isResolved() {
        return resolved;
    }

    @Override
    public String toString() {

        return String.format(
                "T%-3d | %-10s | %-22s | %-12s | P%d | %s | %s",
                ticketNumber,user,summary,category,priority,creationTime,
                resolved ? "Resolved" : "Open"
        );
    }

    @Override
    public boolean equals(Object obj) {

    if (this == obj) {
    return true;
    }

    if (!(obj instanceof Ticket)) {
        return false;
    }

    Ticket other = (Ticket) obj;
    return user.equalsIgnoreCase(other.user)&& summary.equalsIgnoreCase(other.summary);
}
@Override
public int hashCode() {

    return Objects.hash(
            user.toLowerCase(Locale.ROOT),summary.toLowerCase(Locale.ROOT)
    );
}
}