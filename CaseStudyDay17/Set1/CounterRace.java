package CaseStudyDay17.Set1;


import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class CounterRace {

    static int plainCounter = 0;
    static int syncCounter = 0;

    static AtomicInteger atomicCounter = new AtomicInteger(0);

    static int lockCounter = 0;

    static ReentrantLock lock = new ReentrantLock();

    static final int THREADS = 4;
    static final int ITERATIONS = 250000;


    static void plainIncrement() {
        plainCounter++;
    }

    static synchronized void syncIncrement() {
        syncCounter++;
    }

    // Version 3: AtomicInteger
    static void atomicIncrement() {
        atomicCounter.incrementAndGet();
    }

    // Version 4: ReentrantLock
    static void lockIncrement() {

        lock.lock();

        try {
            lockCounter++;
        } finally {
            lock.unlock();
        }
    }

    static void runTest(int version) throws InterruptedException {

        Thread[] threads = new Thread[THREADS];

        long start = System.nanoTime();

        for (int i = 0; i < THREADS; i++) {

            threads[i] = new Thread(() -> {

                for (int j = 0; j < ITERATIONS; j++) {

                    switch (version) {

                        case 1:
                            plainIncrement();
                            break;

                        case 2:
                            syncIncrement();
                            break;

                        case 3:
                            atomicIncrement();
                            break;

                        case 4:
                            lockIncrement();
                            break;
                    }
                }
            });
        }

        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long end = System.nanoTime();

        long timeTaken = (end - start) / 1_000_000;

        switch (version) {

            case 1:
                System.out.println("plain " + plainCounter
                        + " " + timeTaken + " ms");
                break;

            case 2:
                System.out.println("synchronized " + syncCounter
                        + " " + timeTaken + " ms");
                break;

            case 3:
                System.out.println("atomic " + atomicCounter.get()
                        + " " + timeTaken + " ms");
                break;

            case 4:
                System.out.println("lock " + lockCounter
                        + " " + timeTaken + " ms");
                break;
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        runTest(1);
        runTest(2);
        runTest(3);
        runTest(4);
    }
}
