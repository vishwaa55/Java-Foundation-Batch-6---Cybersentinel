
package CaseStudyDay17.Set2;

import java.util.*;
import java.util.concurrent.*;

public class GradeDesk {

    record Paper(String student, int[] marks){}
    static double grade(Paper paper) throws InterruptedException {
        Thread.sleep(300);
        if (paper.marks().length == 0) {
            throw new IllegalArgumentException("no marks for " + paper.student());
        }

        int total = 0;
        for (int m : paper.marks()) {
            total += m;
        }
        return (double) total / paper.marks().length;
    }

    static List<Paper> papers() {
        return List.of(
            new Paper("Anita", new int[]{80, 90, 85}),
            new Paper("Bharath", new int[]{70, 75, 80}),
            new Paper("Chitra", new int[]{95, 88, 92}),
            new Paper("Dev", new int[]{60, 65, 70}),
            new Paper("Esha", new int[]{78, 82, 80}),
            new Paper("Farhan", new int[]{55, 65, 60})
        );
    }

    static void task1() throws Exception {
        System.out.println("\nTASK 1: Sequential:");
        long start = System.currentTimeMillis();

        for (Paper p : papers()) {
            double average = grade(p);
            System.out.println(p.student() + " -> " + average);
        }

        long end = System.currentTimeMillis();
        System.out.println("sequential: " + (end - start) + " ms");
    }
    static void task2() throws Exception {
        System.out.println("\nTASK 2: Fixed Thread Pool:");
        ExecutorService pool = Executors.newFixedThreadPool(3);

        try {
            long start = System.currentTimeMillis();
            List<Future<Double>> results = new ArrayList<>();
            for (Paper p : papers()) {
                results.add(pool.submit(() -> grade(p)));
            }
            for (int i = 0; i < results.size(); i++) {
                System.out.println(papers().get(i).student() +
                    " -> " + results.get(i).get()
                );
            }

            long end = System.currentTimeMillis();
            System.out.println("parallel: " + (end - start) + " ms");
        } 
        finally {
            pool.shutdown();
        }
    }
    static void compare(int threadCount) throws Exception {

        ExecutorService pool =Executors.newFixedThreadPool(threadCount);

        try {
            long start = System.currentTimeMillis();
            List<Future<Double>> results = new ArrayList<>();
            for (Paper p : papers()) {
                results.add(pool.submit(() -> grade(p)));
            }
            for (Future<Double> f : results) {
                f.get();
            }

            long end = System.currentTimeMillis();
            System.out.println("threads " + threadCount + ": " +
                (end - start) + " ms"
            );

        } finally {
            pool.shutdown();
        }
    }

    static void task3() throws Exception {

        System.out.println("\nTASK 3: Pool Comparison:");
        compare(1);
        compare(2);
        compare(3);
        compare(6);
    }
    static void task4() throws Exception {

        System.out.println("\nTASK 4: Exception Handling:");
        ExecutorService pool = Executors.newFixedThreadPool(3);
        try {
            List<Paper> list = new ArrayList<>(papers());
            list.add(new Paper("Gita", new int[]{}));

            List<Future<Double>> results = new ArrayList<>();
            for (Paper p : list) {
                results.add(pool.submit(() -> grade(p)));
            }

            for (int i = 0; i < list.size(); i++) {
                try {
                    double average = results.get(i).get();
                    System.out.println(list.get(i).student() + " -> " + average);

                } catch (ExecutionException e) {
                    System.out.println(list.get(i).student() +
                        " failed: " + e.getCause().getMessage()
                    );
                }
            }

        } 
        finally {
            pool.shutdown();
        }
    }

    static void task5() throws Exception {
        System.out.println("\nTASK 5: Timeout:");
        ExecutorService pool = Executors.newSingleThreadExecutor();

        try {
            Future<Double> future = pool.submit(() -> {
                Thread.sleep(2000);
                return 99.0;
            });
            try {
                double result = future.get(500, TimeUnit.MILLISECONDS);
                System.out.println(result);

            } catch (TimeoutException e) {
                System.out.println("slow paper not ready after 500 ms");
            }

        } finally {
            pool.shutdown();
        }
    }
    static void task6() throws Exception {
        System.out.println("\nTASK 6: Virtual Threads:");
        List<Paper> list = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            list.add(
                new Paper("S" + i, new int[]{70, 80, 90})
            );
        }
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            long start = System.currentTimeMillis();
            List<Future<Double>> results = new ArrayList<>();
            for (Paper p : list) {
                results.add(pool.submit(() -> grade(p)));
            }

            for (Future<Double> f : results) {
                f.get();
            }
            long end = System.currentTimeMillis();
            System.out.println("fixed pool of 4: " + (end - start) + " ms");
        } finally {
            pool.shutdown();
        }
        long start = System.currentTimeMillis();
        double total = 0;
        try (ExecutorService executor =Executors.newVirtualThreadPerTaskExecutor()) {

            List<Future<Double>> results = new ArrayList<>();
            for (Paper p : list) {
                results.add(executor.submit(() -> grade(p)));
            }

            for (Future<Double> f : results) {
                total += f.get();
            }
        }
        long end = System.currentTimeMillis();

        System.out.println("class average: " + total / list.size());
        System.out.println("virtual threads: " + (end - start) + " ms");
    }
    public static void main(String[] args) throws Exception {

        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
    }
}
