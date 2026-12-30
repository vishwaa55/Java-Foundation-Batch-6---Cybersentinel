package CaseStudyDay17.Set1;

import java.util.concurrent.locks.ReentrantLock;

public class SeatsBooking {
static int seatsLeft = 5;
static int booked = 0;
    // static ReentrantLock lock = new ReentrantLock();
static void book(String student) {
        if (seatsLeft > 0) {
        pause(20);
        synchronized(SeatsBooking.class){
        seatsLeft--;
        booked++;
        }
        }
}
static void pause(long ms) {
try {
Thread.sleep(ms);
} catch (InterruptedException e) {
Thread.currentThread().interrupt();
}
}
public static void main(String[] args) throws InterruptedException {
Thread[] students = new Thread[12];
for (int i = 0; i < students.length; i++) {
String name = "S" + (i + 1);
students[i] = new Thread(() -> book(name), name);
}
for (Thread t : students) {
t.start();
}
for (Thread t : students) {
t.join();
}
System.out.println("booked = " + booked + ", seatsLeft = " + seatsLeft);
}
}
