package CaseStudyDay17.Set3;

public class Heartbeat {

    public static void main(String[] args) throws InterruptedException {

        Thread heartbeat = new Thread(() -> {
            while (true) {
                System.out.println("heartbeat");
                try {
                Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "heartbeat");

        heartbeat.setDaemon(true);
        System.out.println("daemon? " + heartbeat.isDaemon());
        heartbeat.start();

        Thread.sleep(700);
        System.out.println("main: portal closing");
    }
}

