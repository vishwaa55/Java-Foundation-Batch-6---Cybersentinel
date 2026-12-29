package Set2;
import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import java.util.stream.*;

public class ServerLogAnalytics {
    record LogEntry(LocalDateTime time, String service, String level, long responseMs, String message) {}

    static Optional<LogEntry> parse(String line) {
        try {
            String[] p = line.split("\\|", 5);
            if (p.length != 5) return Optional.empty();
            return Optional.of(new LogEntry(
                    LocalDateTime.parse(p[0]),
                    p[1], p[2], Long.parseLong(p[3]), p[4]));

        } 
        catch (RuntimeException e) {
            return Optional.empty();
        }
    }

    static List<LogEntry> loadWithLoop(Path path) throws Exception {
        List<LogEntry> entries =new ArrayList<>();
        try (BufferedReader reader =Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                parse(line).ifPresent(entries::add);
            }
        }
        return entries;
    }

    public static void main(String[] args) throws Exception {
        Path path = Path.of(args.length > 0 ?args[0] : "server.log");
        long start = System.nanoTime();
        List<LogEntry> entries;
        long malformed;
        try (Stream<String> lines = Files.lines(path)) {
            List<Optional<LogEntry>> parsed = lines.map(ServerLogAnalytics::parse).toList();
            malformed = parsed.stream().filter(Optional::isEmpty).count();
            entries = parsed.stream().flatMap(Optional::stream).toList();

        }
        long streamTime = System.nanoTime() - start;

        List<String> firstTenErrors = entries.stream()
            .filter(e -> e.level().equalsIgnoreCase("ERROR"))
            .map(LogEntry::message)
            .flatMap(message -> Stream.of(message))
            .distinct().sorted().limit(10).toList();

        Map<LocalDateTime, Long> errorsPerHour =entries.stream()
                .filter(e -> e.level().equalsIgnoreCase("ERROR"))
                .collect(Collectors.groupingBy(
                        e -> e.time().withMinute(0).withSecond(0).withNano(0),
                        TreeMap::new, Collectors.counting()));

        Map<String, Double> averageByService = entries.stream()
                .collect(Collectors.groupingBy(LogEntry::service, TreeMap::new,
                    Collectors.averagingDouble(LogEntry::responseMs)));

        Optional<LogEntry> reducedMax = entries.stream()
            .reduce((a, b) -> a.responseMs() >= b.responseMs() ? a : b);
        Optional<LogEntry> normalMax = entries.stream()
        .max(Comparator.comparingLong(LogEntry::responseMs));

        String services = entries.stream()
                .map(LogEntry::service)
                .distinct().sorted()
                .collect(Collectors.joining(", "));

        start = System.nanoTime();

        List<LogEntry> loopEntries = loadWithLoop(path);
        long loopTime = System.nanoTime() -start;

        start = System.nanoTime();
        long parallelErrors = entries.parallelStream().filter(e -> e.level().equalsIgnoreCase("ERROR")).count();
        long parallelTime = System.nanoTime() - start;

        try (BufferedWriter out = Files.newBufferedWriter(Path.of("server_log_report.txt"))) {
            out.write("Valid lines: " + entries.size());
            out.write("Malformed lines: " +malformed);
            out.write("First 10 distinct error messages: " + firstTenErrors);
            out.write("Errors per hour: " + errorsPerHour);
            out.write("Average response time by service: " + averageByService);
            out.write("Maximum using reduce: " +reducedMax.map(LogEntry::responseMs).orElse(-1L));
            out.write("Maximum using max: " + normalMax.map(LogEntry::responseMs).orElse(-1L));
            out.write("Services: " + services);
            out.write("Stream parse time ns: " + streamTime);
            out.write("Loop parse time ns: " + loopTime);
            out.write("Parallel error count: " + parallelErrors);
            out.write("Parallel filter time ns: " + parallelTime);
        }

        System.out.println("Valid lines: " + entries.size() + ", malformed: " + malformed);
        System.out.println("First 10 errors: " + firstTenErrors);
        System.out.println("Errors per hour: " + errorsPerHour);
        System.out.println("Average response by service: " + averageByService);
        System.out.println("Max response: " + reducedMax.map(LogEntry::responseMs).orElse(-1L));
        System.out.println("Max response (max): " + normalMax.map(LogEntry::responseMs).orElse(-1L));
        System.out.println("Services: " + services);
        System.out.println("Stream ns: " + streamTime + ", loop ns: " +loopTime + ", parallel filter ns: " +parallelTime);
    }
}
