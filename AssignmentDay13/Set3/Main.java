package AssignmentDay13.Set3;

import java.util.*;
import java.time.LocalDate;

public class Main {

    static AttendanceRecord parseAttendance(String line) {

        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Empty attendance line");
        }
        String[] parts = line.strip().split("\\|", -1);

        if (parts.length != 4) {
            throw new IllegalArgumentException("Expected 4 fields");
        }
        String id = parts[0].strip();
        String name = parts[1].strip();
        String dateText = parts[2].strip();
        String statusText = parts[3].strip();

        if (statusText.length() != 1) {
            throw new IllegalArgumentException("Invalid attendance status");
        }

        LocalDate date = LocalDate.parse(dateText);
        return new AttendanceRecord(id,name,date,statusText.toUpperCase().charAt(0));
    }

    static void generateReport(
            Map<Course, Map<Learner, int[]>> attendance
    ) {

        for (Course course : attendance.keySet()) {

            System.out.println("\nCOURSE: " + course);
            System.out.println("=".repeat(65));
            System.out.printf("%-12s %-20s %-12s %10s%n","ID", "LEARNER", "ATTENDANCE", "PERCENT");
            System.out.println("-".repeat(65));

            Map<Learner, int[]> learners = attendance.get(course);

            for (Map.Entry<Learner, int[]> entry : learners.entrySet()) {
                Learner learner = entry.getKey();
                int present = entry.getValue()[0];
                int total = entry.getValue()[1];
                double percentage = (present * 100.0) / total;

                System.out.printf(
                        "%-12s %-20s %-12s %9.2f%%%n",
                        learner.getLearnerId().substring(0, 4),
                        learner.getName(),
                        present + "/" + total,
                        percentage
                );
            }

            System.out.println("=".repeat(65));
        }
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Map<Course, Map<Learner, int[]>> attendance =new HashMap<>();

            Course javaCourse = new Course("C101", "Java Programming");

            attendance.put(javaCourse, new HashMap<>());
            Map<Learner, int[]> learners = attendance.get(javaCourse);

            System.out.println("ATTENDANCE REPORT GENERATOR ");
            System.out.println("Enter number of attendance records: ");

            int count = Integer.parseInt(sc.nextLine().strip());

            if (count <= 0 || count > 200) {
                throw new IllegalArgumentException(
                        "Enter a number between 1 and 200"
                );
            }

            System.out.println("\nEnter records in this format:");

            System.out.println("L101|Asha|2024-03-01|P");

            System.out.println("Enter P for Present and A for Absent.");

            for (int i = 1; i <= count; i++) {

                System.out.print("\nRecord " + i + ": ");
                String line = sc.nextLine();
                try {
                    AttendanceRecord record =parseAttendance(line);

                    Learner learner = new Learner(
                            record.learnerId(),
                            record.learnerName()
                    );

                    int[] stats = learners.getOrDefault(
                            learner,
                            new int[2]
                    );

                    if (record.status() == 'P') {
                        stats[0]++;
                    }
                    stats[1]++;
                    learners.put(learner, stats);
                    System.out.println("Record accepted.");

                } catch (Exception e) {

                    System.out.println("Malformed record: " + e.getMessage());
                }
            }

            System.out.println("\n--- ATTENDANCE REPORT ---");

            generateReport(attendance);
            System.out.println("\n--- IMMUTABLE RECORD ---");

            AttendanceRecord sample = new AttendanceRecord(
                    "L101",
                    "Asha",
                    LocalDate.of(2024, 3, 1),
                    'P'
            );

            System.out.println(sample);
            System.out.println("Learner ID: " + sample.learnerId());

            System.out.println("Learner Name: " + sample.learnerName());

            System.out.println("Date: " +sample.date());

            System.out.println("Status: " + sample.status());


            System.out.println("\nSTRING COMPARISON:");

            String str = "Attendance";
            str.concat(" Report");
            System.out.println("String: " + str);

            StringBuilder builder = new StringBuilder("Attendance");
            builder.append(" Report");

            System.out.println("StringBuilder: " + builder);

            StringBuffer buffer = new StringBuffer("Attendance");
            buffer.append(" Report");

            System.out.println("StringBuffer: " + buffer);

            System.out.println("\nTHREAD SAFETY:");

            StringBuffer sharedBuffer = new StringBuffer();

            Thread t1 = new Thread(() -> {
                for (int i = 0; i < 100; i++) {
                    sharedBuffer.append("A");
                }
            });

            Thread t2 = new Thread(() -> {
                for (int i = 0; i < 100; i++) {
                    sharedBuffer.append("B");
                }
            });

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            System.out.println(
                    "Characters appended by both threads: " +
                    sharedBuffer.length()
            );

            System.out.println("Expected characters: 200");

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid number.");

        } catch (IllegalArgumentException e) {

            System.out.println("Input error: " + e.getMessage());

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Thread execution interrupted.");

        } catch (Exception e) {

            System.out.println("Unexpected error: " + e.getMessage());

        }
    }
}