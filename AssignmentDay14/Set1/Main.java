package AssignmentDay14.Set1;

import java.util.*;
import java.time.LocalDateTime;

public class Main {
    static Comparator<Ticket> ticketComparator =
            Comparator.comparingInt(Ticket::getPriority)
                    .reversed()
                    .thenComparing(Ticket::getCreationTime)
                    .thenComparingInt(Ticket::getTicketNumber);

    static List<Ticket> createTickets() {

        List<Ticket> tickets = new ArrayList<>();

        LocalDateTime base = LocalDateTime.of(2026, 12, 28, 9, 0);

        tickets.add(new Ticket(1, "Asha", "Login issue", "Technical", 5, base.plusMinutes(1), false));
        tickets.add(new Ticket(2, "Rahul", "Payment failed", "Billing", 4, base.plusMinutes(2), false));
        tickets.add(new Ticket(3, "Priya", "Password reset", "Account", 3, base.plusMinutes(3), true));
        tickets.add(new Ticket(4, "Arun", "Network issue", "Technical", 5, base.plusMinutes(4), false));
        tickets.add(new Ticket(5, "Asha", "Login issue", "Technical", 2, base.plusMinutes(5), false));
        tickets.add(new Ticket(6, "Kiran", "Refund request", "Billing", 3, base.plusMinutes(6), false));
        tickets.add(new Ticket(7, "Rahul", "App crash", "Technical", 5, base.plusMinutes(7), false));
        tickets.add(new Ticket(8, "Meena", "Account locked", "Account", 4, base.plusMinutes(8), true));
        tickets.add(new Ticket(9, "Arun", "Slow internet", "Technical", 2, base.plusMinutes(9), false));
        tickets.add(new Ticket(10, "Priya", "Course access", "Account", 3, base.plusMinutes(10), false));

        tickets.add(new Ticket(11, "Kiran", "Invoice error", "Billing", 4, base.plusMinutes(11), false));
        tickets.add(new Ticket(12, "Asha", "Login issue", "Technical", 5, base.plusMinutes(12), false));
        tickets.add(new Ticket(13, "Rahul", "Payment failed", "Billing", 2, base.plusMinutes(13), false));
        tickets.add(new Ticket(14, "Meena", "Password reset", "Account", 5, base.plusMinutes(14), false));
        tickets.add(new Ticket(15, "Arun", "Printer issue", "Technical", 1, base.plusMinutes(15), true));
        // tickets.add(new Ticket(16, "Priya", "Refund request", "Billing", 4, base.plusMinutes(16), false));
        // tickets.add(new Ticket(17, "Kiran", "Login issue", "Technical", 3, base.plusMinutes(17), false));
        // tickets.add(new Ticket(18, "Rahul", "Account locked", "Account", 5, base.plusMinutes(18), false));
        // tickets.add(new Ticket(19, "Meena", "Payment failed", "Billing", 2, base.plusMinutes(19), false));
        // tickets.add(new Ticket(20, "Arun", "Network issue", "Technical", 4, base.plusMinutes(20), false));

        // tickets.add(new Ticket(21, "Asha", "Email issue", "Technical", 3, base.plusMinutes(21), true));
        // tickets.add(new Ticket(22, "Priya", "App crash", "Technical", 5, base.plusMinutes(22), false));
        // tickets.add(new Ticket(23, "Kiran", "Course access", "Account", 2, base.plusMinutes(23), false));
        // tickets.add(new Ticket(24, "Meena", "Refund request", "Billing", 4, base.plusMinutes(24), false));
        // tickets.add(new Ticket(25, "Rahul", "Slow internet", "Technical", 1, base.plusMinutes(25), true));
        // tickets.add(new Ticket(26, "Arun", "Payment failed", "Billing", 3, base.plusMinutes(26), false));
        // tickets.add(new Ticket(27, "Arun", "Network issue", "Technical", 5, base.plusMinutes(27), false));
        // tickets.add(new Ticket(28, "Asha", "Account locked", "Account", 4, base.plusMinutes(28), false));
        // tickets.add(new Ticket(29, "Priya", "Invoice error", "Billing", 2, base.plusMinutes(29), false));
        // tickets.add(new Ticket(30, "Kiran", "App crash", "Technical", 5, base.plusMinutes(30), false));

        return tickets;
    }


    public static void main(String[] args) {

        List<Ticket> tickets = createTickets();
        System.out.println("TOTAL TICKETS RECEIVED: " + tickets.size());

        tickets.sort(Comparator.comparing(Ticket::getCreationTime));

        LinkedHashSet<Ticket> uniqueTickets = new LinkedHashSet<>();
        for (Ticket ticket : tickets) {
            uniqueTickets.add(ticket);
        }

        System.out.println("AFTER DUPLICATE REMOVAL:");
        System.out.println("Original tickets: " + tickets.size());
        System.out.println("Unique tickets: " + uniqueTickets.size());
        System.out.println("Duplicates removed: " +(tickets.size() - uniqueTickets.size()));

        for (Ticket ticket : uniqueTickets) {
            System.out.println(ticket);
        }



        System.out.println("SORTED TICKET LIST:");

        List<Ticket> sortedTickets=new ArrayList<>(uniqueTickets);
        sortedTickets.sort(ticketComparator);
        for (Ticket ticket :sortedTickets) {
            System.out.println(ticket);
        }

        System.out.println("WORK QUEUE:");
        PriorityQueue<Ticket> workQueue =new PriorityQueue<>(ticketComparator);
        workQueue.addAll(uniqueTickets);
        System.out.println("Serving tickets by priority:");

        while (!workQueue.isEmpty()) {
            Ticket ticket = workQueue.poll();
            System.out.println("Serving Ticket " + ticket.getTicketNumber() +
                    " | Priority: " + ticket.getPriority());
        }

        System.out.println(" TICKETS PER CATEGORY:");

        HashMap<String, Integer> categoryCount = new HashMap<>();

        for (Ticket ticket:uniqueTickets) {
            categoryCount.put(ticket.getCategory(),categoryCount.getOrDefault(ticket.getCategory(), 0) + 1);
        }

        for (Map.Entry<String, Integer> entry :categoryCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        System.out.println("TICKETS PER USER:");
        TreeMap<String, Integer> userCount = new TreeMap<>();
        for (Ticket ticket : uniqueTickets) {
            userCount.put(ticket.getUser(),
                    userCount.getOrDefault(ticket.getUser(), 0) + 1);
        }

        for (Map.Entry<String, Integer> entry :
                userCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("REMOVING RESOLVED TICKETS:");
        Iterator<Ticket> iterator = uniqueTickets.iterator();

        int removed = 0;
        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();
            if (ticket.isResolved()) {
                System.out.println("Removing Ticket: " + ticket.getTicketNumber());
                iterator.remove();
                removed++;
            }
        }

        System.out.println("Resolved tickets removed: " + removed);
        System.out.println(
            "Remaining open tickets: " + uniqueTickets.size()
        );


        System.out.println("FINAL OPEN TICKETS:");

        for (Ticket ticket : uniqueTickets) {
            System.out.println(ticket);
        }
    }
}