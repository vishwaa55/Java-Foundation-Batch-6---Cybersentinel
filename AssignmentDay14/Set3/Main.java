package AssignmentDay14.Set3;

import java.util.*;
import java.time.LocalDateTime;

public class Main {
    static class Registration {

        private Course course;
        private Learner learner;
        public Registration(Course course, Learner learner) {

            if (course == null || learner == null) {
                throw new IllegalArgumentException("Course and learner are required");
            }
            this.course = course;
            this.learner = learner;
        }

        public Course getCourse() {
            return course;
        }

        public Learner getLearner() {
            return learner;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof Registration)) {
                return false;
            }
            Registration other = (Registration) obj;
            return course.getCourseName().equalsIgnoreCase(other.course.getCourseName()) && 
                learner.getLearnerId() == other.learner.getLearnerId();
        }

        @Override
        public int hashCode() {
            return Objects.hash(
                    course.getCourseName().toLowerCase(Locale.ROOT),
                    learner.getLearnerId()
            );
        }

        @Override
        public String toString() {
            return String.format(
                    "%-15s | %s",
                    course.getCourseName(),
                    learner
            );
        }
    }
    static Comparator<Registration> waitlistComparator =
            Comparator.comparing((Registration r) -> r.getLearner().isSenior()).reversed()
            .thenComparing(r -> r.getLearner().getRegistrationTime())
            .thenComparingInt(r -> r.getLearner().getLearnerId());

    static int calculateTotalCapacity(List<? extends Course> courses) {

        int total = 0;
        for (Course course : courses) {
            total += course.getCapacity();
        }
        return total;
    }


    static List<Registration> createRegistrations( Course java, Course sql){
        LocalDateTime base =LocalDateTime.of(2026, 12, 28, 9, 0);
        List<Registration> registrations = new ArrayList<>();

        registrations.add(new Registration(java,
                new Learner(101, "Asha", 90, true, base.plusMinutes(10))));

        registrations.add(new Registration(java,
                new Learner(102, "Ravi", 95, false, base)));

        registrations.add(new Registration(java,
                new Learner(103, "Meena", 88, true, base.plusMinutes(20))));

        // Duplicate registration: Asha registering again for Java

        registrations.add(new Registration(java,
                new Learner(101, "Asha", 90, true, base.plusMinutes(30))));

        // SQL registrations

        registrations.add(new Registration(sql,
                new Learner(101, "Asha", 90, true, base.plusMinutes(5))));

        registrations.add(new Registration(sql,
                new Learner(104, "Kiran", 92, false, base.plusMinutes(2))));

        registrations.add(new Registration(sql,
                new Learner(105, "Priya", 85, true, base.plusMinutes(15))));

        return registrations;
    }


    public static void main(String[] args) {
        try {
            Course java = new Course("Java", 2);
            Course sql = new Course("SQL", 2);

            List<Course> courses = Arrays.asList(java, sql);
            List<Registration> registrations =createRegistrations(java, sql);

            System.out.println("COURSE REGISTRATIONS:");
            for (Registration registration : registrations) {
                System.out.println(registration);
            }

            HashSet<Registration> uniqueRegistrations =new HashSet<>();

            for (Registration registration : registrations) {
                uniqueRegistrations.add(registration);
            }
            int duplicatesRemoved=registrations.size() - uniqueRegistrations.size();
            System.out.println("DUPLICATE REMOVAL:");

            System.out.println("Total registrations: " + registrations.size());
            System.out.println("Unique registrations: " + uniqueRegistrations.size());
            System.out.println("Duplicates removed: " + duplicatesRemoved);

            List<Registration> finalRoster = new ArrayList<>();
            List<Registration> waitlisted = new ArrayList<>();

            for (Course course : courses) {
                PriorityQueue<Registration> queue =new PriorityQueue<>(waitlistComparator);

                for (Registration registration : uniqueRegistrations) {
                    if (registration.getCourse().getCourseName()
                            .equalsIgnoreCase(course.getCourseName())) {
                        queue.offer(registration);
                    }
                }

                int seatsFilled = 0;
                while (!queue.isEmpty()) {

                    Registration registration = queue.poll();

                        if (seatsFilled < course.getCapacity()) {
                            finalRoster.add(registration);
                            System.out.println("\nPromoted: " + registration.getLearner().getName() +" -> " + course.getCourseName());
                            seatsFilled++;

                        } else {
                            waitlisted.add(registration);
                        }
                }
            }

            System.out.println("\nFINAL COURSE ROSTER:");

            Comparator<Registration> rosterComparator =
                    Comparator.comparing(
                            (Registration r) ->r.getCourse().getCourseName())
                    .thenComparing(
                            (Registration r) ->r.getLearner().getScore(),
                            Comparator.reverseOrder())
                    .thenComparing(r -> r.getLearner().getName(),
                            String.CASE_INSENSITIVE_ORDER);

            Collections.sort(finalRoster, rosterComparator);
            for (Registration registration : finalRoster) {
                System.out.println(registration);
            }

            System.out.println("WAITLISTED LEARNER:");

            for (Registration registration :waitlisted) {
                System.out.println(registration);
            }

            System.out.println("LEARNERS SORTED BY SCORE:");

            TreeSet<Learner> scoreRanking = new TreeSet<>();
            for (Registration registration : uniqueRegistrations) {
                scoreRanking.add(registration.getLearner());
            }

            for (Learner learner :scoreRanking) {
                System.out.println(learner);
            }

            System.out.println("TOTAL COURSE CAPACITY:");

            System.out.println("Total seats: " + calculateTotalCapacity(courses));


            System.out.println("ARRAYS UTILITIES:");

            int[] scores = {85, 95, 70, 90, 80};
            Arrays.sort(scores);
            System.out.println("Sorted scores: " + Arrays.toString(scores));
            int searchScore = 90;
            int index = Arrays.binarySearch(scores, searchScore);
            System.out.println("Score 90 found at index: " + index);


            System.out.println("\nREVERSED ROSTER:");

            List<Registration> reversedRoster =new ArrayList<>(finalRoster);

            Collections.reverse(reversedRoster);
            for (Registration registration : reversedRoster) {
                System.out.println(registration);
            }

            System.out.println("\nUNMODIFIABLE ROSTER:");

            List<Registration> readOnlyRoster = Collections.unmodifiableList(finalRoster);

            System.out.println("Roster size: " + readOnlyRoster.size());

            try {

                readOnlyRoster.add(
                        new Registration(
                                java,
                                new Learner(106,"Vijay",80,false, LocalDateTime.now())
                        )
                );

            } catch (UnsupportedOperationException e) {
                System.out.println(
                        "Modification blocked: roster is unmodifiable"
                );
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Input error: " + e.getMessage());

        } 
        catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
