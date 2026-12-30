package CaseStudyDay17.Set3;

import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class Monitor {

    static final String[] PAGES = {"home", "courses", "results"};
    static int total(Map<String, Integer> map) {

        int sum = 0;
        for (int v : map.values()) {
            sum += v;
        }
        return sum;
    }

    static void hammer(Runnable task)throws InterruptedException {

        Thread[] threads = new Thread[4];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(task);
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Map<String, Integer> map = new HashMap<>();
        hammer(() -> {

            for (int i = 0; i < 10000; i++) {
                String page = PAGES[i % PAGES.length];
                map.put(page,map.getOrDefault(page, 0) + 1);
            }
        });

        System.out.println("HashMap total: " + total(map));

        Map<String, Integer> concurrentMap =new ConcurrentHashMap<>();

        hammer(() -> {
            for (int i = 0; i < 10000; i++) {
                String page = PAGES[i % PAGES.length];
                concurrentMap.merge(page,1, Integer::sum);
            }
        });

        System.out.println("ConcurrentHashMap total: " + total(concurrentMap));

        HashMap<String, Integer> hashMap = new HashMap<>();

        hashMap.put(null, 1);
        System.out.println("HashMap accepted a null key");

        ConcurrentHashMap<String, Integer> chm =new ConcurrentHashMap<>();

        try {
            chm.put(null, 1);
            System.out.println(
                "ConcurrentHashMap accepted a null key"
            );
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap rejected a null key");
        }
    }
}
